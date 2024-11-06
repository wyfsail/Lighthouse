package cn.tecgui.clientbigdata.annotations;
import cn.tecgui.clientbigdata.utils.AddressUtils;
import cn.tecgui.clientbigdata.utils.RegionUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

@Aspect
@Component
public class OperationLogAspect {
    private static final Logger logger = LoggerFactory.getLogger(OperationLogAspect.class);

    @Before("@annotation(OperationLog)")
    public void logClientIp(JoinPoint joinPoint) {
        HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
        String clientIp = request.getRemoteAddr();
        String city=RegionUtils.getCityInfo(clientIp);
        String address=AddressUtils.getRealAddressByIP(clientIp);
        logger.info(clientIp);
        logger.info(city);
        logger.info(address);
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getSignature().getDeclaringTypeName();

        logger.info("Method: {}.{} called by client IP: {}", className, methodName, clientIp);
    }
    /**
     * 定义切入点，拦截所有注解为OperationLog的方法
     */
    @Around("@annotation(OperationLog)")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        try {
            // 执行方法
            return joinPoint.proceed();
        } finally {
            long elapsedTime = System.currentTimeMillis() - start;
            String methodName = joinPoint.getSignature().getName();
            Object[] args = joinPoint.getArgs();

            StringBuilder sb = new StringBuilder();
            for (Object arg : args) {
                sb.append(arg).append(", ");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2);
            }

            logger.info("Method: {}({}) executed in {} ms", methodName, sb.toString(), elapsedTime);
        }
    }
}
