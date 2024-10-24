if (typeof Promise !== "undefined" && !Promise.prototype.finally) {
  Promise.prototype.finally = function(callback) {
    const promise = this.constructor;
    return this.then(
      (value) => promise.resolve(callback()).then(() => value),
      (reason) => promise.resolve(callback()).then(() => {
        throw reason;
      })
    );
  };
}
;
if (typeof uni !== "undefined" && uni && uni.requireGlobal) {
  const global = uni.requireGlobal();
  ArrayBuffer = global.ArrayBuffer;
  Int8Array = global.Int8Array;
  Uint8Array = global.Uint8Array;
  Uint8ClampedArray = global.Uint8ClampedArray;
  Int16Array = global.Int16Array;
  Uint16Array = global.Uint16Array;
  Int32Array = global.Int32Array;
  Uint32Array = global.Uint32Array;
  Float32Array = global.Float32Array;
  Float64Array = global.Float64Array;
  BigInt64Array = global.BigInt64Array;
  BigUint64Array = global.BigUint64Array;
}
;
if (uni.restoreGlobal) {
  uni.restoreGlobal(Vue, weex, plus, setTimeout, clearTimeout, setInterval, clearInterval);
}
(function(vue) {
  "use strict";
  function formatAppLog(type, filename, ...args) {
    if (uni.__log__) {
      uni.__log__(type, filename, ...args);
    } else {
      console[type].apply(console, [...args, filename]);
    }
  }
  function resolveEasycom(component, easycom) {
    return typeof component === "string" ? easycom : component;
  }
  const _export_sfc = (sfc, props) => {
    const target = sfc.__vccOpts || sfc;
    for (const [key, val] of props) {
      target[key] = val;
    }
    return target;
  };
  const _sfc_main$2 = {
    name: "tuiListCell",
    emits: ["click"],
    props: {
      //是否有箭头
      arrow: {
        type: Boolean,
        default: false
      },
      //V2.3.0+
      arrowColor: {
        type: String,
        default: ""
      },
      //是否有点击效果
      hover: {
        type: Boolean,
        default: true
      },
      //隐藏线条
      unlined: {
        type: Boolean,
        default: false
      },
      //V2.3.0+
      lineColor: {
        type: String,
        default: ""
      },
      //线条左偏移距离
      lineLeft: {
        type: [Number, String],
        default: -1
      },
      //线条右偏移距离
      lineRight: {
        type: [Number, String],
        default: 0
      },
      padding: {
        type: String,
        default: ""
      },
      marginTop: {
        type: [Number, String],
        default: 0
      },
      marginBottom: {
        type: [Number, String],
        default: 0
      },
      //背景颜色
      backgroundColor: {
        type: String,
        default: "#fff"
      },
      //字体大小
      size: {
        type: Number,
        default: 0
      },
      //字体颜色
      color: {
        type: String,
        default: ""
      },
      //圆角值
      radius: {
        type: [Number, String],
        default: 0
      },
      //箭头偏移距离
      arrowRight: {
        type: [Number, String],
        default: 30
      },
      index: {
        type: Number,
        default: 0
      }
    },
    computed: {
      getArrowColor() {
        return this.arrowColor || uni && uni.$tui && uni.$tui.tuiListCell.arrowColor || "#c0c0c0";
      },
      getLineColor() {
        return this.lineColor || uni && uni.$tui && uni.$tui.tuiListCell.lineColor || "#eaeef1";
      },
      getLineLeft() {
        let left = this.lineLeft;
        if (left === -1) {
          left = uni && uni.$tui && uni.$tui.tuiListCell.lineLeft;
        }
        return left === void 0 || left === null ? 30 : left;
      },
      getPadding() {
        return this.padding || uni && uni.$tui && uni.$tui.tuiListCell.padding || "26rpx 30rpx";
      },
      getColor() {
        return this.color || uni && uni.$tui && uni.$tui.tuiListCell.color || "#333";
      },
      getSize() {
        return this.size || uni && uni.$tui && uni.$tui.tuiListCell.size || 28;
      }
    },
    methods: {
      handleClick() {
        this.$emit("click", {
          index: this.index
        });
      }
    }
  };
  function _sfc_render$1(_ctx, _cache, $props, $setup, $data, $options) {
    return vue.openBlock(), vue.createElementBlock(
      "view",
      {
        class: vue.normalizeClass(["tui-list-class tui-list-cell", [
          $props.radius && $props.radius != "0" ? "tui-radius" : "",
          $props.hover ? "tui-cell-hover" : ""
        ]]),
        style: vue.normalizeStyle({ backgroundColor: $props.backgroundColor, fontSize: $options.getSize + "rpx", color: $options.getColor, padding: $options.getPadding, borderRadius: $props.radius + "rpx", marginTop: $props.marginTop + "rpx", marginBottom: $props.marginBottom + "rpx" }),
        onClick: _cache[0] || (_cache[0] = (...args) => $options.handleClick && $options.handleClick(...args))
      },
      [
        vue.renderSlot(_ctx.$slots, "default", {}, void 0, true),
        !$props.unlined ? (vue.openBlock(), vue.createElementBlock(
          "view",
          {
            key: 0,
            class: "tui-cell__line",
            style: vue.normalizeStyle({ borderBottomColor: $options.getLineColor, left: $options.getLineLeft + "rpx", right: $props.lineRight + "rpx" })
          },
          null,
          4
          /* STYLE */
        )) : vue.createCommentVNode("v-if", true),
        $props.arrow ? (vue.openBlock(), vue.createElementBlock(
          "view",
          {
            key: 1,
            class: "tui-cell__arrow",
            style: vue.normalizeStyle({ borderColor: $options.getArrowColor, right: $props.arrowRight + "rpx" })
          },
          null,
          4
          /* STYLE */
        )) : vue.createCommentVNode("v-if", true)
      ],
      6
      /* CLASS, STYLE */
    );
  }
  const __easycom_0 = /* @__PURE__ */ _export_sfc(_sfc_main$2, [["render", _sfc_render$1], ["__scopeId", "data-v-5d1fed30"], ["__file", "C:/Users/LL318/Desktop/project/app/node_modules/thorui-uni/lib/thorui/tui-list-cell/tui-list-cell.vue"]]);
  const form = {
    //非必填情况下,如果值为空,则不进行校验
    //当出现错误时返回错误消息，否则返回空即为验证通过
    /*
     formData:Object 表单对象。{key:value,key:value},key==rules.name
     rules: Array [{name:name,rule:[],msg:[],validator:[],{name:name,rule:[],msg:[],validator:[]}]
    		name:name 属性=> 元素的名称
    		rule:字符串数组 ["required","isMobile","isEmail","isCarNo","isIdCard","isAmount","isNum","isChinese","isNotChinese","isEnglish",isEnAndNo","isSpecial","isEmoji",""isDate","isUrl","isSame:key","range:[1,9]","minLength:9","maxLength:Number","isKeyword:key1,key2,key3..."]
    		msg:数组 []。 与数组 rule 长度相同,对应的错误提示信息
    		validator:[{msg:'错误消息',method:Function}]，自定义验证方法组，函数约定：(value)=>{ return true or false}
    */
    validation: function(formData, rules) {
      for (let item of rules) {
        let key = item.name;
        let rule = item.rule;
        let validator = item.validator;
        let msgArr = item.msg;
        if (!key || !rule || rule.length === 0 || !msgArr || msgArr.length === 0 || !~rule.indexOf(
          "required"
        ) && formData[key].toString().length === 0) {
          continue;
        }
        for (let i = 0, length = rule.length; i < length; i++) {
          let ruleItem = rule[i];
          let msg = msgArr[i];
          if (!msg || !ruleItem)
            continue;
          let value = null;
          if (~ruleItem.indexOf(":")) {
            let temp = ruleItem.split(":");
            ruleItem = temp[0];
            value = temp[1];
          }
          let isError = false;
          switch (ruleItem) {
            case "required":
              isError = form._isNullOrEmpty(formData[key]);
              break;
            case "isMobile":
              isError = !form._isMobile(formData[key]);
              break;
            case "isEmail":
              isError = !form._isEmail(formData[key]);
              break;
            case "isCarNo":
              isError = !form._isCarNo(formData[key]);
              break;
            case "isIdCard":
              isError = !form._isIdCard(formData[key]);
              break;
            case "isAmount":
              isError = !form._isAmount(formData[key]);
              break;
            case "isNum":
              isError = !form._isNum(formData[key]);
              break;
            case "isChinese":
              isError = !form._isChinese(formData[key]);
              break;
            case "isNotChinese":
              isError = !form._isNotChinese(formData[key]);
              break;
            case "isEnglish":
              isError = !form._isEnglish(formData[key]);
              break;
            case "isEnAndNo":
              isError = !form._isEnAndNo(formData[key]);
              break;
            case "isEnOrNo":
              isError = !form._isEnOrNo(formData[key]);
              break;
            case "isSpecial":
              isError = form._isSpecial(formData[key]);
              break;
            case "isEmoji":
              isError = form._isEmoji(formData[key]);
              break;
            case "isDate":
              isError = !form._isDate(formData[key]);
              break;
            case "isUrl":
              isError = !form._isUrl(formData[key]);
              break;
            case "isSame":
              isError = !form._isSame(formData[key], formData[value]);
              break;
            case "range":
              let range = null;
              try {
                range = JSON.parse(value);
                if (range.length <= 1) {
                  throw new Error("range值传入有误！");
                }
              } catch (e) {
                return "range值传入有误！";
              }
              isError = !form._isRange(formData[key], range[0], range[1]);
              break;
            case "minLength":
              isError = !form._minLength(formData[key], value);
              break;
            case "maxLength":
              isError = !form._maxLength(formData[key], value);
              break;
            case "isKeyword":
              isError = !form._isKeyword(formData[key], value);
              break;
          }
          if (isError) {
            return msg;
          }
        }
        if (validator && validator.length > 0) {
          for (let model of validator) {
            let func = model.method;
            if (func && !func(formData[key])) {
              return model.msg;
            }
          }
        }
      }
      return "";
    },
    //允许填写字符串null或者undefined
    _isNullOrEmpty: function(value) {
      return value === null || value === "" || value === void 0 ? true : false;
    },
    _isMobile: function(value) {
      return /^(?:13\d|14\d|15\d|16\d|17\d|18\d|19\d)\d{5}(\d{3}|\*{3})$/.test(value);
    },
    _isEmail: function(value) {
      return /^[a-z0-9]+([._\\-]*[a-z0-9])*@([a-z0-9]+[-a-z0-9]*[a-z0-9]+.){1,63}[a-z0-9]+$/.test(value);
    },
    _isCarNo: function(value) {
      const xreg = /^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领A-Z]{1}[A-Z]{1}(([0-9]{5}[DF]$)|([DF][A-HJ-NP-Z0-9][0-9]{4}$))/;
      const creg = /^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领A-Z]{1}[A-Z]{1}[A-HJ-NP-Z0-9]{4}[A-HJ-NP-Z0-9挂学警港澳]{1}$/;
      if (value.length === 7) {
        return creg.test(value);
      } else if (value.length === 8) {
        return xreg.test(value);
      } else {
        return false;
      }
    },
    _isIdCard: function(value) {
      let idCard = value;
      if (idCard.length == 15) {
        return this.__isValidityBrithBy15IdCard;
      } else if (idCard.length == 18) {
        let arrIdCard = idCard.split("");
        if (this.__isValidityBrithBy18IdCard(idCard) && this.__isTrueValidateCodeBy18IdCard(arrIdCard)) {
          return true;
        } else {
          return false;
        }
      } else {
        return false;
      }
    },
    __isTrueValidateCodeBy18IdCard: function(arrIdCard) {
      let sum = 0;
      let Wi = [7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2, 1];
      let ValideCode = [1, 0, 10, 9, 8, 7, 6, 5, 4, 3, 2];
      if (arrIdCard[17].toLowerCase() == "x") {
        arrIdCard[17] = 10;
      }
      for (let i = 0; i < 17; i++) {
        sum += Wi[i] * arrIdCard[i];
      }
      let valCodePosition = sum % 11;
      if (arrIdCard[17] == ValideCode[valCodePosition]) {
        return true;
      } else {
        return false;
      }
    },
    __isValidityBrithBy18IdCard: function(idCard18) {
      let year = idCard18.substring(6, 10);
      let month = idCard18.substring(10, 12);
      let day = idCard18.substring(12, 14);
      let temp_date = new Date(year, parseFloat(month) - 1, parseFloat(day));
      if (temp_date.getFullYear() != parseFloat(year) || temp_date.getMonth() != parseFloat(month) - 1 || temp_date.getDate() != parseFloat(day)) {
        return false;
      } else {
        return true;
      }
    },
    __isValidityBrithBy15IdCard: function(idCard15) {
      let year = idCard15.substring(6, 8);
      let month = idCard15.substring(8, 10);
      let day = idCard15.substring(10, 12);
      let temp_date = new Date(year, parseFloat(month) - 1, parseFloat(day));
      if (temp_date.getYear() != parseFloat(year) || temp_date.getMonth() != parseFloat(month) - 1 || temp_date.getDate() != parseFloat(day)) {
        return false;
      } else {
        return true;
      }
    },
    _isAmount: function(value) {
      return /^([0-9]*[.]?[0-9])[0-9]{0,1}$/.test(value);
    },
    _isNum: function(value) {
      return /^[0-9]+$/.test(value);
    },
    //是否全部为中文
    _isChinese: function(value) {
      let reg = /^[\u4e00-\u9fa5]+$/;
      return value !== "" && reg.test(value) && !form._isSpecial(value) && !form._isEmoji(value);
    },
    //是否不包含中文，可以有特殊字符
    _isNotChinese: function(value) {
      let reg = /.*[\u4e00-\u9fa5]+.*$/;
      let result = true;
      if (reg.test(value)) {
        result = false;
      }
      return result;
    },
    _isEnglish: function(value) {
      return /^[a-zA-Z]*$/.test(value);
    },
    _isEnAndNo: function(value) {
      return /^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{8,20}$/.test(value);
    },
    _isEnOrNo: function(value) {
      let reg = /.*[\u4e00-\u9fa5]+.*$/;
      let result = true;
      if (reg.test(value) || form._isSpecial(value) || form._isEmoji(value)) {
        result = false;
      }
      return result;
    },
    _isSpecial: function(value) {
      let regEn = /[`~!@#$%^&*()_+<>?:"{},.\/;'[\]]/im, regCn = /[·！#￥（——）：；“”‘、，|《。》？、【】[\]]/im;
      if (regEn.test(value) || regCn.test(value)) {
        return true;
      }
      return false;
    },
    _isEmoji: function(value) {
      return /\uD83C[\uDF00-\uDFFF]|\uD83D[\uDC00-\uDE4F]/g.test(value);
    },
    _isDate: function(value) {
      const reg = /^(?:(?!0000)[0-9]{4}-(?:(?:0[1-9]|1[0-2])-(?:0[1-9]|1[0-9]|2[0-8])|(?:0[13-9]|1[0-2])-(?:29|30)|(?:0[13578]|1[02])-31)|(?:[0-9]{2}(?:0[48]|[2468][048]|[13579][26])|(?:0[48]|[2468][048]|[13579][26])00)-02-29)$/;
      return reg.test(value);
    },
    _isUrl: function(value) {
      return /^((https?|ftp|file):\/\/)?([\da-z\.-]+)\.([a-z\.]{2,6})(:[0-9]{1,5})?((\/?)|(\/[\\\w_!~*\\'()\\\.;?:@&=+$,%#-]+)+\/?)$/.test(value);
    },
    _isSame: function(value1, value2) {
      return value1 === value2;
    },
    _isRange: function(value, range1, range2) {
      if (!range1 && range1 != 0 && (!range2 && range2 != 0)) {
        return true;
      } else if (!range1 && range1 != 0) {
        return value <= range2;
      } else if (!range2 && range2 != 0) {
        return value >= range1;
      } else {
        return value >= range1 && value <= range2;
      }
    },
    _minLength: function(value, min) {
      return value.length >= Number(min);
    },
    _maxLength: function(value, max) {
      return value.length <= Number(max);
    },
    _isKeyword: function(value, keywords) {
      let result = true;
      if (!keywords)
        return result;
      let key = keywords.split(",");
      for (let i = 0, len = key.length; i < len; i++) {
        if (~value.indexOf(key[i])) {
          result = false;
          break;
        }
      }
      return result;
    }
  };
  const form$1 = {
    validation: form.validation
  };
  const _sfc_main$1 = {
    __name: "login",
    setup(__props, { expose: __expose }) {
      __expose();
      function checkKeyword(value) {
        if (~value.indexOf("***")) {
          return false;
        }
        return true;
      }
      let rules = [{
        name: "mobile",
        rule: ["required", "isMobile"],
        msg: ["请输入手机号", "请输入正确的手机号"]
      }, {
        name: "password",
        rule: ["required", "isEnAndNo"],
        msg: ["请输入密码", "密码为8~20位数字和字母组合"]
      }, {
        name: "amount",
        rule: ["required", "isAmount"],
        msg: ["请输入金额", "请输入正确的金额，允许保留两位小数"]
      }, {
        name: "custom",
        rule: ["required"],
        msg: ["请输入自定义内容"],
        validator: [{
          msg: "内容不可包含非法字符***",
          method: checkKeyword
        }]
      }];
      const formSubmit = (e) => {
        let formData = e.detail.value;
        let checkRes = form$1.validation(formData, rules);
        if (!checkRes) {
          uni.showToast({
            title: "验证通过!",
            icon: "none"
          });
        } else {
          uni.showToast({
            title: checkRes,
            icon: "none"
          });
        }
      };
      const formReset = (e) => {
        formatAppLog("log", "at pages/login/login.vue:93", "清空数据");
      };
      const __returned__ = { checkKeyword, get rules() {
        return rules;
      }, set rules(v) {
        rules = v;
      }, formSubmit, formReset, get form() {
        return form$1;
      } };
      Object.defineProperty(__returned__, "__isScriptSetup", { enumerable: false, value: true });
      return __returned__;
    }
  };
  function _sfc_render(_ctx, _cache, $props, $setup, $data, $options) {
    const _component_tui_list_cell = resolveEasycom(vue.resolveDynamicComponent("tui-list-cell"), __easycom_0);
    return vue.openBlock(), vue.createElementBlock("view", { class: "container" }, [
      vue.createElementVNode(
        "form",
        {
          onSubmit: $setup.formSubmit,
          onReset: $setup.formReset
        },
        [
          vue.createVNode(_component_tui_list_cell, { hover: false }, {
            default: vue.withCtx(() => [
              vue.createElementVNode("view", { class: "tui-line-cell" }, [
                vue.createElementVNode("view", { class: "tui-title" }, "手机号"),
                vue.createElementVNode("input", {
                  "placeholder-class": "tui-phcolor",
                  class: "tui-input",
                  name: "mobile",
                  placeholder: "请输入手机号",
                  maxlength: "50",
                  type: "text"
                })
              ])
            ]),
            _: 1
            /* STABLE */
          }),
          vue.createVNode(_component_tui_list_cell, { hover: false }, {
            default: vue.withCtx(() => [
              vue.createElementVNode("view", { class: "tui-line-cell" }, [
                vue.createElementVNode("view", { class: "tui-title" }, "密码"),
                vue.createElementVNode("input", {
                  password: "",
                  "placeholder-class": "tui-phcolor",
                  class: "tui-input",
                  name: "pwd",
                  placeholder: "请输入密码",
                  maxlength: "50",
                  type: "text"
                })
              ])
            ]),
            _: 1
            /* STABLE */
          }),
          vue.createVNode(_component_tui_list_cell, {
            hover: false,
            unlined: ""
          }, {
            default: vue.withCtx(() => [
              vue.createElementVNode("view", { class: "tui-line-cell" }, [
                vue.createElementVNode("view", { class: "tui-title" }, "金额"),
                vue.createElementVNode("input", {
                  "placeholder-class": "tui-phcolor",
                  class: "tui-input",
                  name: "amount",
                  placeholder: "请输入金额,允许保留两位小数",
                  maxlength: "50",
                  type: "digit"
                })
              ])
            ]),
            _: 1
            /* STABLE */
          }),
          vue.createVNode(_component_tui_list_cell, {
            hover: false,
            unlined: ""
          }, {
            default: vue.withCtx(() => [
              vue.createElementVNode("view", { class: "tui-line-cell" }, [
                vue.createElementVNode("view", { class: "tui-title" }, "自定义"),
                vue.createElementVNode("input", {
                  "placeholder-class": "tui-phcolor",
                  class: "tui-input",
                  name: "custom",
                  placeholder: "自定义验证,屏蔽***",
                  maxlength: "50"
                })
              ])
            ]),
            _: 1
            /* STABLE */
          }),
          vue.createElementVNode("view", { class: "tui-btn-box" }, [
            vue.createElementVNode("button", {
              class: "tui-button-primary",
              "hover-class": "tui-button-hover",
              formType: "submit",
              type: "primary"
            }, "Submit"),
            vue.createElementVNode("button", {
              class: "tui-button-primary tui-button-gray",
              "hover-class": "tui-button-gray_hover",
              formType: "reset"
            }, "Reset")
          ])
        ],
        32
        /* NEED_HYDRATION */
      )
    ]);
  }
  const PagesLoginLogin = /* @__PURE__ */ _export_sfc(_sfc_main$1, [["render", _sfc_render], ["__file", "C:/Users/LL318/Desktop/project/app/pages/login/login.vue"]]);
  __definePage("pages/login/login", PagesLoginLogin);
  const _sfc_main = {
    onLaunch: function() {
      formatAppLog("log", "at App.vue:4", "App Launch");
    },
    onShow: function() {
      formatAppLog("log", "at App.vue:7", "App Show");
    },
    onHide: function() {
      formatAppLog("log", "at App.vue:10", "App Hide");
    }
  };
  const App = /* @__PURE__ */ _export_sfc(_sfc_main, [["__file", "C:/Users/LL318/Desktop/project/app/App.vue"]]);
  function createApp() {
    const app = vue.createVueApp(App);
    return {
      app
    };
  }
  const { app: __app__, Vuex: __Vuex__, Pinia: __Pinia__ } = createApp();
  uni.Vuex = __Vuex__;
  uni.Pinia = __Pinia__;
  __app__.provide("__globalStyles", __uniConfig.styles);
  __app__._component.mpType = "app";
  __app__._component.render = () => {
  };
  __app__.mount("#app");
})(Vue);
