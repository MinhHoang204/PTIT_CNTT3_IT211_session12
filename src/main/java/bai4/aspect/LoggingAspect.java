package bai4.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Before("execution(* com.example.studentapi.controller.*.*(..))")
    public void beforeController(
            JoinPoint joinPoint
    ) {

        log.info(
                "Controller Method: {}",
                joinPoint.getSignature().getName()
        );

        log.info(
                "Arguments: {}",
                Arrays.toString(joinPoint.getArgs())
        );
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.studentapi.service.*.*(..))",
            throwing = "ex"
    )
    public void afterThrowing(
            JoinPoint joinPoint,
            Exception ex
    ) {

        log.warn(
                "Exception in Service Method: {} - Message: {}",
                joinPoint.getSignature().getName(),
                ex.getMessage()
        );
    }

    @Around("execution(* com.example.studentapi.controller.*.*(..))")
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