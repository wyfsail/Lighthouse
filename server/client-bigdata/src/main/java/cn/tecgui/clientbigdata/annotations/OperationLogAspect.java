package cn.tecgui.clientbigdata.annotations;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OperationLogAspect {
    private static final Logger logger = LoggerFactory.getLogger(OperationLogAspect.class);
    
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
                sb.setLength(sb.length() - 2); // 去掉最后一个逗号和空格
            }

            logger.info("Method: {}({}) executed in {} ms", methodName, sb.toString(), elapsedTime);
        }
    }
}
