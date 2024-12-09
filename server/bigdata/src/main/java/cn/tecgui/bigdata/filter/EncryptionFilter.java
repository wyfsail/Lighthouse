//package cn.tecgui.bigdata.filter;
//
//import cn.tecgui.bigdata.entity.CustomRequestWrapper;
//import cn.tecgui.bigdata.entity.vo.common.RequestData;
//import cn.tecgui.bigdata.service.EncryptionService;
//import cn.tecgui.bigdata.utils.RedisUtils;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.apache.commons.io.IOUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.MethodParameter;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.method.HandlerMethod;
//import org.springframework.web.servlet.HandlerExecutionChain;
//import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
//import org.springframework.web.util.ContentCachingRequestWrapper;
//
//import javax.servlet.Filter;
//import javax.servlet.FilterChain;
//import javax.servlet.FilterConfig;
//import javax.servlet.ServletException;
//import javax.servlet.ServletRequest;
//import javax.servlet.ServletResponse;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.util.Arrays;
//import java.util.Optional;
//
//@Component
//@Order(100)
//public class EncryptionFilter implements Filter {
//
//    @Value("${key.http}")
//    private String httpKey;
//
//    private final ObjectMapper objectMapper = new ObjectMapper();
//    private final EncryptionService encryptionService;
//    private final RedisUtils redisUtils;
//    private final RequestMappingHandlerMapping handlerMapping;
//
//    @Autowired
//    public EncryptionFilter(EncryptionService encryptionService, RedisUtils redisUtils, RequestMappingHandlerMapping handlerMapping) {
//        this.encryptionService = encryptionService;
//        this.redisUtils = redisUtils;
//        this.handlerMapping = handlerMapping;
//    }
//
//    @Override
//    public void init(FilterConfig filterConfig) throws ServletException {
//        // 初始化逻辑
//    }
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        HttpServletResponse httpResponse = (HttpServletResponse) response;
/// /        System.out.println("Filter method is called");
//        // 只处理 POST 和 PUT 请求
//        if (!"POST".equalsIgnoreCase(httpRequest.getMethod()) && !"PUT".equalsIgnoreCase(httpRequest.getMethod())) {
//            chain.doFilter(request, response);
//            return;
//        }
//        // 包装请求对象
//        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(httpRequest);
////        System.out.println("Wrapped request created");
//
//        // 获取Session
//        String uuid="";
//        String key="";
//        HttpSession session = httpRequest.getSession();
////        System.out.println(session);
//        if(session!=null&&session.getAttribute("app-key")!=null&&httpRequest.getMethod().equalsIgnoreCase("POST")){
//            uuid = (String) session.getAttribute("app-key");
//            key = (String) redisUtils.get("key:" + uuid);
//        }else if(httpRequest.getMethod().equalsIgnoreCase("PUT")){
//            System.out.println("put");
//        }else{
//            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN,"session not exit!");
//        }
//        try {
//            String requestBody = IOUtils.toString(wrappedRequest.getInputStream(), StandardCharsets.UTF_8);
////            System.out.println("Request Body: " + requestBody);
//            RequestData requestData = new ObjectMapper().readValue(requestBody, RequestData.class);
//            String _key="";
//            if(httpRequest.getMethod().equals("POST")){
//                _key=key;
//            }else{
//                _key=httpKey;
//            }
//            System.out.println(_key);
//            String encryptedBody = encryptionService.decrypt(requestData.getText(),_key);
////            System.out.println("Decrypted Body: " + encryptedBody);
//
//            // 查找匹配的 HandlerMethod
//            HandlerExecutionChain handlerChain = handlerMapping.getHandler(httpRequest);
//            if (handlerChain == null) {
//                httpResponse.sendError(HttpServletResponse.SC_NOT_FOUND, "No handler found for the request");
//                return;
//            }
//
//            HandlerMethod handlerMethod = (HandlerMethod) handlerChain.getHandler();
//            MethodParameter[] parameters = handlerMethod.getMethodParameters();
////            System.out.println("HandlerMethod found: " + handlerMethod);
//
//            // 查找带有 @RequestBody 注解的参数
//            Optional<MethodParameter> requestBodyParam = Arrays.stream(parameters)
//                    .filter(this::hasRequestBodyAnnotation)
//                    .findFirst();
//
//            if (requestBodyParam.isPresent()) {
//                Class<?> requestBodyType = requestBodyParam.get().getParameterType();
//                Object keyVO = objectMapper.readValue(encryptedBody, requestBodyType);
//                String newRequestBody = objectMapper.writeValueAsString(keyVO);
//                byte[] newBody = newRequestBody.getBytes(StandardCharsets.UTF_8);
//                HttpServletRequest newRequest = new CustomRequestWrapper(wrappedRequest, newBody);
//
//                // 打印调试信息
////                System.out.println("New Request Body: " + newRequestBody);
//
//                // 继续过滤链
//                chain.doFilter(newRequest, response);
//            } else {
//                httpResponse.sendError(HttpServletResponse.SC_BAD_REQUEST, "No @RequestBody parameter found in the handler method");
//            }
//        } catch (Exception e) {
//            e.printStackTrace(); // 打印堆栈信息
//            httpResponse.sendError(HttpServletResponse.SC_BAD_REQUEST, "Failed to parse or decrypt request body: " + e.getMessage());
//        }
//    }
//
//    private boolean hasRequestBodyAnnotation(MethodParameter param) {
//        return param.getParameterAnnotation(RequestBody.class) != null;
//    }
//
//    @Override
//    public void destroy() {
//        // 销毁逻辑
//    }
//}