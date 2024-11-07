package cn.tecgui.bigdata.annotations;

import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.bigdata.domain.SysLog;
import cn.tecgui.bigdata.service.SysLogService;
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

    @Around("@annotation(OperationLog)")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        return joinPoint.proceed();
    }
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