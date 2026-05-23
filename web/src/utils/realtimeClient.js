/* eslint-disable */
const DEFAULT_SERVER_URL = "wss://open.bigmodel.cn/api/paas/v4/realtime";
const OUTPUT_SAMPLE_RATE = 24000;
const INPUT_SAMPLE_RATE = 16000;

function generateEventId() {
  if (typeof crypto !== "undefined" && crypto.randomUUID) {
    return crypto.randomUUID();
  }
  return `evt-${Date.now()}-${Math.random().toString(16).slice(2)}`;
}

function arrayBufferToBase64(buffer) {
  const bytes = new Uint8Array(buffer);
  const chunkSize = 0x8000;
  let binary = "";
  for (let i = 0; i < bytes.length; i += chunkSize) {
    const chunk = bytes.subarray(i, i + chunkSize);
    binary += String.fromCharCode.apply(null, chunk);
  }
  return btoa(binary);
}

function base64ToArrayBuffer(base64) {
  const binary = atob(base64);
  const length = binary.length;
  const buffer = new ArrayBuffer(length);
  const bytes = new Uint8Array(buffer);
  for (let i = 0; i < length; i += 1) {
    bytes[i] = binary.charCodeAt(i);
  }
  return buffer;
}

function float32ToInt16(float32Array) {
  const buffer = new ArrayBuffer(float32Array.length * 2);
  const view = new DataView(buffer);
  for (let i = 0; i < float32Array.length; i += 1) {
    let s = Math.max(-1, Math.min(1, float32Array[i]));
    view.setInt16(i * 2, s < 0 ? s * 0x8000 : s * 0x7fff, true);
  }
  return new Int16Array(buffer);
}

function int16ToFloat32(int16Array) {
  const float32 = new Float32Array(int16Array.length);
  for (let i = 0; i < int16Array.length; i += 1) {
    const value = int16Array[i];
    float32[i] = value < 0 ? value / 0x8000 : value / 0x7fff;
  }
  return float32;
}

class GLMRealtimeClient {
  constructor({ apiKey, serverUrl, urlFetcher } = {}) {
    this.apiKey = apiKey;
    this.serverUrl = serverUrl || DEFAULT_SERVER_URL;
    this.urlFetcher = urlFetcher;
    this.listeners = {};
    this.audioChunks = 0;
    this.videoFrameTimer = null;
    this.videoCanvas = null;
    this.responseCreated = false;
    this.statusTimer = null;
  }

  on(eventName, fn) {
    if (!this.listeners[eventName]) {
      this.listeners[eventName] = [];
    }
    this.listeners[eventName].push(fn);
  }

  off(eventName, fn) {
    if (!this.listeners[eventName]) return;
    this.listeners[eventName] = this.listeners[eventName].filter((handler) => handler !== fn);
  }

  emit(eventName, payload) {
    const handlers = this.listeners[eventName];
    if (!handlers) return;
    handlers.forEach((handler) => handler(payload));
  }

  async start({ videoElement } = {}) {
    if (!this.apiKey && !this.urlFetcher) {
      throw new Error("GLMRealtimeClient requires an apiKey or urlFetcher");
    }
    this.videoElement = videoElement;
    await this._acquireMedia();
    await this._setupAudioCapture();
    await this._connectWebSocket();
    this._startVideoFrameLoop();
  }

  async stop() {
    this.responseCreated = false;
    this._stopAudioCapture();
    this._stopVideoFrameLoop();
    if (this.ws && this.ws.readyState === WebSocket.OPEN) {
      this._sendEvent("response.cancel");
      this.ws.close();
    }
    if (this.ws) {
      this.ws = null;
    }
    if (this.localStream) {
      this.localStream.getTracks().forEach((track) => track.stop());
      this.localStream = null;
    }
    if (this.audioContext) {
      await this.audioContext.close();
      this.audioContext = null;
    }
    if (this.playbackAudioContext) {
      await this.playbackAudioContext.close();
      this.playbackAudioContext = null;
    }
  }

  _postStatus(message) {
    this.emit("status", message);
  }

  async _acquireMedia() {
    const constraints = {
      audio: { channelCount: 1 },
      video: { width: { ideal: 360 }, height: { ideal: 640 } },
    };
    this.localStream = await navigator.mediaDevices.getUserMedia(constraints);
    if (this.videoElement) {
      this.videoElement.srcObject = this.localStream;
      this.videoElement.onloadedmetadata = () => {
        this.videoElement.play().catch(() => {});
      };
    }
  }

  async _setupAudioCapture() {
    this.audioContext = new AudioContext({ sampleRate: INPUT_SAMPLE_RATE });
    await this.audioContext.resume();
    this.playbackAudioContext = new AudioContext({ sampleRate: OUTPUT_SAMPLE_RATE });
    await this.playbackAudioContext.resume();

    const source = this.audioContext.createMediaStreamSource(this.localStream);
    const processor = this.audioContext.createScriptProcessor(2048, 1, 1);
    source.connect(processor);
    processor.connect(this.audioContext.destination);
    this.processorNode = processor;
    this.processorNode.onaudioprocess = (event) => {
      if (!this.ws || this.ws.readyState !== WebSocket.OPEN) return;
      const channelData = event.inputBuffer.getChannelData(0);
      const int16 = float32ToInt16(channelData);
      const base64 = arrayBufferToBase64(int16.buffer);
      this._sendEvent("input_audio_buffer.append", { audio: base64 });
      if (!this.responseCreated && this.audioChunks >= 5) {
        this._sendResponseCreate();
      }
      this.audioChunks += 1;
    };
    this.sourceNode = source;
  }

  _stopAudioCapture() {
    if (this.processorNode) {
      this.processorNode.disconnect();
      this.processorNode.onaudioprocess = null;
      this.processorNode = null;
    }
    if (this.sourceNode) {
      this.sourceNode.disconnect();
      this.sourceNode = null;
    }
  }

  async _connectWebSocket() {
    const signedUrl = this.urlFetcher
      ? await this.urlFetcher()
      : `${this.serverUrl}?authorization=${encodeURIComponent(`Bearer ${this.apiKey}`)}`;

    console.log("realtime url", signedUrl);

    if (!signedUrl) {
      throw new Error("无法获取实时通话地址");
    }
    return new Promise((resolve, reject) => {
      this.ws = new WebSocket(signedUrl);
      this.ws.onopen = () => {
        this._postStatus("WebSocket 已连接");
        this._sendSessionUpdate();
        this._sendTranscriptionSessionUpdate();
        resolve();
      };
      this.ws.onerror = (event) => {
        this.emit("error", event);
        reject(new Error("WebSocket 连接失败"));
      };
      this.ws.onclose = () => {
        this._postStatus("WebSocket 连接关闭");
      };
      this.ws.onmessage = (event) => {
        this._handleServerMessage(event.data);
      };
    });
  }

  _sendSessionUpdate() {
    const payload = {
      session: {
        model: "glm-realtime-flash",
        modalities: ["audio", "text"],
        instructions:
          "你是一个温柔而贴心的数字人助手，基于视频通话场景，请适配用户情绪并提供稳定陪伴。",
        voice: "tongtong",
        input_audio_format: "pcm16",
        output_audio_format: "pcm",
        input_audio_noise_reduction: { type: "far_field" },
        turn_detection: {
          type: "server_vad",
          create_response: true,
          interrupt_response: true,
          prefix_padding_ms: 300,
          silence_duration_ms: 500,
          threshold: 0.5,
        },
        temperature: 0.6,
        max_response_output_tokens: "inf",
        beta_fields: {
          chat_mode: "video_passive",
          tts_source: "e2e",
          auto_search: true,
          greeting_config: {
            enable: true,
            content: "你好，我是小智，请随时告诉我你的心情。",
          },
        },
      },
      type: "session.update",
    };
    this._sendEvent("session.update", payload);
  }

  _sendTranscriptionSessionUpdate() {
    const payload = {
      session: {
        input_audio_format: "pcm16",
        input_audio_noise_reduction: { type: "far_field" },
        modalities: ["text", "audio"],
        turn_detection: {
          type: "server_vad",
          prefix_padding_ms: 300,
          silence_duration_ms: 500,
          threshold: 0.5,
          create_response: true,
          interrupt_response: true,
        },
      },
      type: "transcription_session.update",
    };
    this._sendEvent("transcription_session.update", payload);
  }

  _sendResponseCreate() {
    if (this.responseCreated) return;
    this._sendEvent("response.create");
    this.responseCreated = true;
  }

  _sendEvent(type, payload = {}) {
    if (!this.ws || this.ws.readyState !== WebSocket.OPEN) return;
    const event = {
      event_id: generateEventId(),
      client_timestamp: Date.now(),
      type,
      ...payload,
    };
    this.ws.send(JSON.stringify(event));
  }

  _handleServerMessage(raw) {
    let parsed;
    try {
      parsed = JSON.parse(raw);
    } catch (error) {
      return;
    }
    if (Array.isArray(parsed.events)) {
      parsed.events.forEach((evt) => this._dispatchEvent(evt));
    } else if (parsed.type) {
      this._dispatchEvent(parsed);
    }
  }

  _dispatchEvent(evt) {
    if (!evt || !evt.type) return;
    this.emit(evt.type, evt);
    if (evt.type === "error") {
      this.emit("error", evt);
    }
    if (evt.type.startsWith("response.audio.delta") || evt.type === "response.audio.delta") {
      this._playRemoteAudio(evt.delta);
    } else if (evt.type === "response.text.delta") {
      this.emit("text.delta", evt.delta);
    } else if (evt.type === "response.text.done") {
      this.emit("text.done", evt.text);
    }
  }

  _ensurePlaybackContext() {
    if (this.playbackAudioContext && this.playbackAudioContext.state === "suspended") {
      this.playbackAudioContext.resume().catch(() => {});
    }
  }

  _playRemoteAudio(base64) {
    if (!base64) return;
    this._ensurePlaybackContext();
    const buffer = base64ToArrayBuffer(base64);
    const int16 = new Int16Array(buffer);
    const float32 = int16ToFloat32(int16);
    const audioBuffer = this.playbackAudioContext.createBuffer(1, float32.length, OUTPUT_SAMPLE_RATE);
    audioBuffer.copyToChannel(float32, 0, 0);
    const source = this.playbackAudioContext.createBufferSource();
    source.buffer = audioBuffer;
    source.connect(this.playbackAudioContext.destination);
    source.start();
  }

  _startVideoFrameLoop() {
    if (!this.videoElement) return;
    if (!this.videoCanvas) {
      this.videoCanvas = document.createElement("canvas");
      this.videoContext = this.videoCanvas.getContext("2d");
    }
    this.videoFrameTimer = window.setInterval(() => {
      if (!this.videoElement.videoWidth || !this.videoElement.videoHeight) return;
      this.videoCanvas.width = this.videoElement.videoWidth;
      this.videoCanvas.height = this.videoElement.videoHeight;
      this.videoContext.drawImage(this.videoElement, 0, 0, this.videoCanvas.width, this.videoCanvas.height);
      const dataUrl = this.videoCanvas.toDataURL("image/jpeg", 0.7).split(",")[1];
      if (dataUrl) {
        this._sendEvent("input_audio_buffer.append_video_frame", { video_frame: dataUrl });
      }
    }, 330);
  }

  _stopVideoFrameLoop() {
    if (this.videoFrameTimer) {
      clearInterval(this.videoFrameTimer);
      this.videoFrameTimer = null;
    }
  }
}

export default GLMRealtimeClient;

