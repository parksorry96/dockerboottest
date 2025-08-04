package com.bs.boot.boottest.common.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class MyApsect {

    @Before("execution(* com.bs.boot.boottest.common.websocket..afterConnection*(..))")
    public void beforeLog(JoinPoint joinPoint){
        log.debug("==== AOP적용하기 ====");
        Signature signature = joinPoint.getSignature();
        log.debug(signature.getDeclaringType()+" "+signature.getName());
    }
}
