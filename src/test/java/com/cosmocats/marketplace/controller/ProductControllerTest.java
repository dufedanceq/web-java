package com.cosmocats.marketplace.controller;

import com.cosmocats.marketplace.dto.ProductDTO;
import com.cosmocats.marketplace.security.NoAuthSecurityConfig;
import com.cosmocats.marketplace.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@ActiveProfiles("no-auth")
@Import(NoAuthSecurityConfig.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateProduct() throws Exception {
        ProductDTO product = new ProductDTO();
        product.setName("Galaxy Wool");
        product.setPrice(BigDecimal.TEN);

        when(productService.createProduct(any())).thenReturn(product);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated());
    }

    @Test
    void shouldGetAll() throws Exception {
        when(productService.getAllProducts()).thenReturn(List.of(new ProductDTO()));
        mockMvc.perform(get("/api/products")).andExpect(status().isOk());
    }

    @Test
    void shouldGetById() throws Exception {
        ProductDTO product = new ProductDTO();
        product.setName("Star");
        when(productService.getProductById(123L)).thenReturn(product);
        mockMvc.perform(get("/api/products/123")).andExpect(status().isOk());
    }

    @Test
    void shouldUpdate() throws Exception {
        ProductDTO product = new ProductDTO();
        product.setName("Galaxy Wool");
        product.setPrice(BigDecimal.TEN);
        
        when(productService.updateProduct(eq(123L), any())).thenReturn(product);
        
        mockMvc.perform(put("/api/products/123")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isOk());
    }

    @Test
    void shouldDelete() throws Exception {
        doNothing().when(productService).deleteProduct(123L);
        mockMvc.perform(delete("/api/products/123")).andExpect(status().isNoContent());
    }
    
    @Test
    void shouldFailValidation() throws Exception {
        ProductDTO invalid = new ProductDTO();
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }
}