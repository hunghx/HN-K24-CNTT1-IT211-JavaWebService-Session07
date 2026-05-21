package com.bank.digital.transaction.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
@Aspect
@Component // Bean
public class TransactionAspect {
// can thiệp trc khi phuowgn thwucs đc gọi  lấy đc thời gian bắt đầu
// can thiệp sau khi phương thức hoàn thành  để lấy thời gian kết thúc
    // trừ thời gian => kết quả

    @Around("execution(* com.bank.digital.transaction.service.*.*(..))")
    public Object processTimingMethod(ProceedingJoinPoint joinPoint){
        // phương thức nào đang đc gọi
        String methodName = joinPoint.getSignature().getName();
//        đo thời gian
        long startTime = System.currentTimeMillis();
        // chạy phuwogn thức
        Object rs ;
        try {
            rs = joinPoint.proceed();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        long duration = System.currentTimeMillis() - startTime;
        System.out.println(methodName +" thực thi "+ duration+" ms");
        return rs;
    }
}

// Kích hoạt Aspect :
// Main Class : Enable
// Component : ASpect
