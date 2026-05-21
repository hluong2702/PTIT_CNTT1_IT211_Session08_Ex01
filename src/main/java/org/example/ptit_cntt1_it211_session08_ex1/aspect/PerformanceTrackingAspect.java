package org.example.ptit_cntt1_it211_session08_ex1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceTrackingAspect {

    @Around("execution(* org.example.ptit_cntt1_it211_session08_ex1.service.InventoryService.inspectInventory(..)) && args(username, role)")
    public Object measureInspectionTime(ProceedingJoinPoint joinPoint, String username, String role) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsed = System.currentTimeMillis() - start;
            System.out.println("inspectInventory executed in " + elapsed + " ms");
        }
    }
}
