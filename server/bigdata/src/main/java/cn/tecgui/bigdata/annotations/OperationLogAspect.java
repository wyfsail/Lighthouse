package cn.tecgui.bigdata.annotations;

import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.bigdata.domain.sys.SysLog;
import cn.tecgui.bigdata.service.sys.SysLogService;
import cn.tecgui.bigdata.utils.AddressUtils;
import cn.tecgui.bigdata.utils.IPUtils;
import cn.tecgui.bigdata.utils.RegionUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;

@Aspect
@Component
public class OperationLogAspect {
    private static final Logger logger = LoggerFactory.getLogger(OperationLogAspect.class);
    private final SysLogService sysLogService;

    public OperationLogAspect(SysLogService sysLogService) {
        this.sysLogService = sysLogService;
    }

    /**
     * 记录操作日志。
     *
     * @param joinPoint 切入点，用于获取被注解的方法的相关信息。
     * @return 返回被注解方法的执行结果。
     * @throws Throwable 如果被注解方法执行过程中出现异常，则抛出该异常。
     */
    @Around("@annotation(OperationLog)")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        OperationLog operationLog = signature.getMethod().getAnnotation(OperationLog.class);
        LogTypeEnum type = operationLog.type();
        OPerationEnum operation = operationLog.kind();
        String msg = operationLog.msg();
        SysLog sysLog = new SysLog();
        String clientIp = "";
        String city = "";
        String address = "";
        Boolean status = false;
        HttpServletRequest request = null;
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            request = attributes.getRequest();
        }
        // 获取 @RequestBody 对象
        Object[] args = joinPoint.getArgs();
        Object requestBody = null;
        for (Object arg : args) {
            if (arg instanceof HttpServletRequest) {
                continue;
            }
            requestBody = arg;
            break;
        }

        // 访问 @RequestBody 对象的属性
        if (requestBody != null) {
            String requestBodyJson = getRequestBodyJson(requestBody);
            logger.info("Request Body: {}", requestBodyJson);
        }
        if (request != null) {
            clientIp = IPUtils.getIpAddr(request);
            city = RegionUtils.getCityInfo(clientIp);
            address = AddressUtils.getRealAddressByIP(clientIp);
            sysLog.setUserUid(StpUtil.getLoginIdAsLong());
            sysLog.setIp(clientIp);
            sysLog.setIpType(city);
            sysLog.setMsg(msg);
            sysLog.setExtra(operation.code);
            sysLog.setType(type.code);
            sysLog.setIpRegion(address);
        }
        try {
            status = true;
            sysLog.setStatus(true);
            sysLogService.save(sysLog);
        } catch (Exception e) {
            sysLog.setStatus(false);
            sysLogService.save(sysLog);
            throw new RuntimeException(e);
        } finally {
            logger.info("ip:{},region:{},type:{},msg:{},status:{}", clientIp, city, type, msg, status);
        }
        return joinPoint.proceed();
    }


    /**
     * 在执行带有OperationLog注解的方法后，记录日志。
     *
     * @param joinPoint 切入点对象，包含了被拦截方法的相关信息。
     */
    @After("@annotation(OperationLog)")
    public void logAfter(JoinPoint joinPoint) {

    }

    /**
     * 获取请求体的JSON字符串。
     *
     * @param requestBody 需要转换为JSON字符串的请求体对象。
     * @return 如果请求体对象为空，返回空字符串；否则返回该对象的字段名和字段值组成的JSON字符串。
     */
    private String getRequestBodyJson(Object requestBody) {
        if (requestBody == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        Field[] fields = requestBody.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                sb.append(field.getName()).append(": ").append(field.get(requestBody)).append(", ");
            } catch (IllegalAccessException e) {
                logger.error("Error accessing field: " + field.getName(), e);
            }
        }

        if (sb.length() > 0) {
            sb.setLength(sb.length() - 2); // 去掉最后一个逗号和空格
        }

        return sb.toString();
    }
}