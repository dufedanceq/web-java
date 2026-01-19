package com.cosmocats.marketplace.service;

import com.cosmocats.marketplace.dto.ProductDTO;
import com.cosmocats.marketplace.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
@ActiveProfiles("no-auth")
class ProductServiceIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine");

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void cleanDb() {
        productRepository.deleteAll();
    }

    @Test
    void shouldSaveAndRetrieveProductFromRealDb() {
        ProductDTO dto = new ProductDTO();
        dto.setName("Docker Yarn");
        dto.setPrice(BigDecimal.valueOf(50.0));

        ProductDTO created = productService.createProduct(dto);

        assertNotNull(created.getId());
        ProductDTO found = productService.getProductById(created.getId());
        assertEquals("Docker Yarn", found.getName());
    }

    @Test
    void shouldDeleteProductFromRealDb() {
        ProductDTO dto = new ProductDTO();
        dto.setName("To Delete");
        dto.setPrice(BigDecimal.TEN);
        ProductDTO created = productService.createProduct(dto);

        productService.deleteProduct(created.getId());

        assertThrows(RuntimeException.class, () -> productService.getProductById(created.getId()));
    }
}