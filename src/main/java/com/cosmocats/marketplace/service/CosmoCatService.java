package com.cosmocats.marketplace.service;

import com.cosmocats.marketplace.aspect.annotation.CheckFeature;
import com.cosmocats.marketplace.dto.ProductDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CosmoCatService {

    @CheckFeature("feature.cosmoCats.enabled")
    public List<ProductDTO> getCosmoCats() {
        ProductDTO cat = new ProductDTO();
        cat.setName("Captain Whiskers");
        cat.setPrice(BigDecimal.valueOf(999.99));
        return List.of(cat);
    }

    @CheckFeature("feature.kittyProducts.enabled")
    public List<ProductDTO> getKittyProducts() {
        return List.of();
    }
}