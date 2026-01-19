package com.cosmocats.marketplace.service;

import com.cosmocats.marketplace.exception.FeatureNotAvailableException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@WithMockUser
class CosmoCatServiceTest {

    @Autowired
    private CosmoCatService cosmoCatService;

    @Test
    void shouldReturnCats_WhenFeatureEnabled() {
        assertDoesNotThrow(() -> cosmoCatService.getCosmoCats());
    }

    @Test
    void shouldThrowException_WhenFeatureDisabled() {
        assertThrows(FeatureNotAvailableException.class, () -> cosmoCatService.getKittyProducts());
    }
}