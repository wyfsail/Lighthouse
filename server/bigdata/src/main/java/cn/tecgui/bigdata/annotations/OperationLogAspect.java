package cn.tecgui.bigdata.annotations;

import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.bigdata.domain.sys.SysLog;
import cn.tecgui.bigdata.service.sys.SysLogService;
import cn.tecgui.bigdata.utils.AddressUtils;
import cn.tecgui.bigdata.utils.RegionUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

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
     * @param joinPoint 切入点，用于获取被注解的方法的相关信息。
     * @return 返回被注解方法的执行结果。
     * @throws Throwable 如果被注解方法执行过程中出现异常，则抛出该异常。
     */
    @Around("@annotation(OperationLog)")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        return joinPoint.proceed();
    }


    /**
     * 在执行带有OperationLog注解的方法后，记录日志。
     * @param joinPoint 切入点对象，包含了被拦截方法的相关信息。
     */
    @After("@annotation(OperationLog)")
    public void logAfter(JoinPoint joinPoint) {
        long start = System.currentTimeMillis();

        try {
            HttpServletRequest request = null;
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                request = attributes.getRequest();
            }

            if (request != null) {
                String clientIp = request.getRemoteAddr();
                String city = RegionUtils.getCityInfo(clientIp);
                String address = AddressUtils.getRealAddressByIP(clientIp);

                SysLog sysLog = new SysLog();
                sysLog.setUserUid(StpUtil.getLoginIdAsLong());
                sysLog.setIp(clientIp);
                sysLog.setIpType(city);
                sysLog.setIpRegion(address);
                sysLogService.save(sysLog);
            }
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