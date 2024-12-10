//package cn.tecgui.bigdata.filter;
//
//import cn.dev33.satoken.util.SaResult;
//import cn.tecgui.bigdata.entity.vo.common.ResponseData;
//import cn.tecgui.bigdata.service.EncryptionService;
//import cn.tecgui.bigdata.utils.RedisUtils;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
//import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
//import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
//import org.springframework.core.MethodParameter;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.converter.HttpMessageConverter;
//import org.springframework.http.server.ServerHttpRequest;
//import org.springframework.http.server.ServerHttpResponse;
//import org.springframework.http.server.ServletServerHttpRequest;
//import org.springframework.lang.Nullable;
//import org.springframework.stereotype.Component;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
//
//import javax.annotation.PostConstruct;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpSession;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//@ControllerAdvice
//@Component
//public class EncryptionResponseBodyAdvice implements ResponseBodyAdvice<Object> {
//
//    private final EncryptionService encryptionService;
//    private final RedisUtils redisUtils;
//    private final ObjectMapper objectMapper=new ObjectMapper();
//
//    public EncryptionResponseBodyAdvice(EncryptionService encryptionService, RedisUtils redisUtils) {
//        this.encryptionService = encryptionService;
//        this.redisUtils = redisUtils;
//    }
//
//    @PostConstruct
//    public void init() {
//        JavaTimeModule module = new JavaTimeModule();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(formatter));
//        module.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(formatter));
//        objectMapper.registerModule(module);
//    }
//
//    @Override
//    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
//        return true;
//    }
//
//    @Override
//    public Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
//        HttpServletRequest httpRequest = ((ServletServerHttpRequest) request).getServletRequest();
//        HttpSession session = httpRequest.getSession(false);
//
//        if (session == null) {
//            response.setStatusCode(HttpStatus.UNAUTHORIZED);
//            return SaResult.get(401,"session is not exit",null);
//        }
//
//        String uuid = (String) session.getAttribute("app-key");
//        if(uuid == null) {
//            response.setStatusCode(HttpStatus.UNAUTHORIZED);
//            return SaResult.get(401,"key not found in session",null);
//        }
//        String key = (String) redisUtils.get("key:" + uuid);
//
//        if (key == null) {
//            response.setStatusCode(HttpStatus.UNAUTHORIZED);
//            return SaResult.get(401,"Key not found in Redis",null);
//        }
//
//        // 加密响应数据
//        SaResult originalResponse = body != null ? (SaResult) body : SaResult.ok();
//        String data="";
//        try {
//            data=objectMapper.writeValueAsString(originalResponse);
//            System.out.println("realData"+data);
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        }
//        String encryptedResponse = encryptionService.encrypt(data,key);
//
//        // 设置响应内容类型
//        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
//        ResponseData responseData=new ResponseData(encryptedResponse,true);
//        System.out.println(encryptedResponse);
//        System.out.println(responseData);
//        return responseData;
//    }
//}