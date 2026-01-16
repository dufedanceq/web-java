package com.cosmocats.marketplace.aspect;

import com.cosmocats.marketplace.aspect.annotation.CheckFeature;
import com.cosmocats.marketplace.exception.FeatureNotAvailableException;
import com.cosmocats.marketplace.service.FeatureToggleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class FeatureToggleAspect {

    private final FeatureToggleService featureToggleService;

    @Around("@annotation(checkFeature)")
    public Object checkFeatureToggle(ProceedingJoinPoint joinPoint, CheckFeature checkFeature) throws Throwable {
        String featureKey = checkFeature.value();
        
        if (!featureToggleService.check(featureKey)) {
            log.warn("Feature {} is disabled. Blocking access to method: {}", featureKey, joinPoint.getSignature());
            throw new FeatureNotAvailableException("Feature " + featureKey + " is currently disabled.");
        }

        return joinPoint.proceed();
    }
}