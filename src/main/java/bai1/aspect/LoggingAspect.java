package bai1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Before("execution(* com.example.bookapi.controller.*.*(..))")
    public void logBeforeController(
            org.aspectj.lang.JoinPoint joinPoint
    ) {

        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("Controller Method Called: {}", methodName);
        log.info("Arguments: {}", Arrays.toString(args));
    }

    @AfterReturning(
            pointcut = "execution(* com.example.bookapi.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(
            org.aspectj.lang.JoinPoint joinPoint,
            Object result
    ) {
        String methodName = joinPoint.getSignature().getName();
        log.info("Service Method Finished: {}", methodName);
        log.info("Return Value: {}", result);
    }

    @Around("execution(* com.example.bookapi.controller.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        log.info(
                "Execution Time of {} : {} ms",
                joinPoint.getSignature().getName(),
                (end - start)
        );

        return result;
    }
}