package com.cosmocats.marketplace.service;

import com.cosmocats.marketplace.exception.FeatureNotAvailableException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CosmoCatServiceTest {

    @Autowired
    private CosmoCatService cosmoCatService;

    @Test
    void shouldReturnCats_WhenFeatureEnabled() {
        assertDoesNotThrow(() -> cosmoCatService.getCosmoCats());
        
        var cats = cosmoCatService.getCosmoCats();
        assertFalse(cats.isEmpty());
        assertEquals("Captain Whiskers", cats.get(0).getName());
    }

    @Test
    void shouldThrowException_WhenFeatureDisabled() {
        Exception exception = assertThrows(FeatureNotAvailableException.class, () -> {
            cosmoCatService.getKittyProducts();
        });

        assertEquals("Feature feature.kittyProducts.enabled is currently disabled.", exception.getMessage());
    }
}