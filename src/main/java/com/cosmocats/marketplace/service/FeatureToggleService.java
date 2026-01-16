package com.cosmocats.marketplace.service;

import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeatureToggleService {

    private final Environment environment;
    public boolean check(String featureKey) {
        return Boolean.TRUE.equals(environment.getProperty(featureKey, Boolean.class, false));
    }
}