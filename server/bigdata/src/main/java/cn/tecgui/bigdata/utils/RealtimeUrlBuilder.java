package cn.tecgui.bigdata.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.util.UriComponentsBuilder;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.net.URLEncoder;

@Slf4j
public class RealtimeUrlBuilder {

    public static String buildSignedUrl(String apiKey) {
        try {
            String[] parts = apiKey.split("\\.");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid API Key format");
            }

            String id = parts[0];
            String secret = parts[1];
            String host = "open.bigmodel.cn";
            String path = "/api/paas/v4/realtime";
            String date = DateTimeFormatter.RFC_1123_DATE_TIME.withZone(ZoneOffset.UTC).format(Instant.now());
            String requestLine = "GET " + path + " HTTP/1.1";

            String origin = String.format("host: %s\ndate: %s\n%s", host, date, requestLine);
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] signBytes = mac.doFinal(origin.getBytes(StandardCharsets.UTF_8));
            String signature = Base64.getEncoder().encodeToString(signBytes);

            String authorization = String.format("api_key=\"%s\", algorithm=\"hmac-sha256\", headers=\"host date request-line\", signature=\"%s\"", id, signature);
            String encodedAuthorization = URLEncoder.encode(authorization, StandardCharsets.UTF_8.toString());
            String encodedDate = URLEncoder.encode(date, StandardCharsets.UTF_8.toString());

            return String.format("wss://%s%s?authorization=%s&date=%s&host=%s", host, path, encodedAuthorization, encodedDate, host);
        } catch (Exception e) {
            log.error("Failed to build realtime signed url", e);
            return null;
        }
    }
}

