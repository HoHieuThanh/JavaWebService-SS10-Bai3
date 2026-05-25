package com.ex.bai3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* com.ex.bai3.service.InventoryService.*(..))")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        try {

            return joinPoint.proceed();

        } finally {

            long end = System.currentTimeMillis();

            long time = end - start;

            String methodName = joinPoint.getSignature().getName();

            log.info("Hàm {} chạy mất {} ms",
                    methodName,
                    time);

            if (time > 500) {

                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)",
                        methodName,
                        time);
            }
        }
    }
}
