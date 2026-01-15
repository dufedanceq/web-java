package com.cosmocats.marketplace.service;

import com.cosmocats.marketplace.domain.Product;
import com.cosmocats.marketplace.dto.ProductDTO;
import com.cosmocats.marketplace.mapper.ProductMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductService productService;

    private ProductDTO productDTO;
    private Product product;

    @BeforeEach
    void setUp() {
        productDTO = new ProductDTO();
        productDTO.setName("Space Yarn");
        productDTO.setPrice(BigDecimal.valueOf(10.50));

        product = new Product();
        product.setName("Space Yarn");
        product.setPrice(BigDecimal.valueOf(10.50));
    }

    @Test
    void shouldCreateProduct() {
        when(productMapper.toEntity(any(ProductDTO.class))).thenReturn(product);
        when(productMapper.toDto(any(Product.class))).thenReturn(productDTO);

        ProductDTO created = productService.createProduct(productDTO);

        assertNotNull(created);
        assertNotNull(product.getId()); 
    }

    @Test
    void shouldGetProductById() {
        when(productMapper.toEntity(any(ProductDTO.class))).thenReturn(product);
        when(productMapper.toDto(any(Product.class))).thenReturn(productDTO);
        
        productService.createProduct(productDTO);
        String generatedId = product.getId();

        ProductDTO found = productService.getProductById(generatedId);

        assertNotNull(found);
        assertEquals("Space Yarn", found.getName());
    }

    @Test
    void shouldGetAllProducts() {
        when(productMapper.toEntity(any(ProductDTO.class))).thenReturn(product);
        when(productMapper.toDto(any(Product.class))).thenReturn(productDTO);
        
        productService.createProduct(productDTO);

        List<ProductDTO> products = productService.getAllProducts();

        assertFalse(products.isEmpty());
        assertEquals(1, products.size());
    }

    @Test
    void shouldUpdateProduct() {
        when(productMapper.toEntity(any(ProductDTO.class))).thenReturn(product);
        when(productMapper.toDto(any(Product.class))).thenReturn(productDTO);
        productService.createProduct(productDTO);
        String id = product.getId();

        ProductDTO updateInfo = new ProductDTO();
        updateInfo.setName("Updated Name");

        productService.updateProduct(id, updateInfo);

        verify(productMapper).updateProductFromDto(eq(updateInfo), any(Product.class));
    }

    @Test
    void shouldDeleteProduct() {
        when(productMapper.toEntity(any(ProductDTO.class))).thenReturn(product);
        when(productMapper.toDto(any(Product.class))).thenReturn(productDTO);
        productService.createProduct(productDTO);
        String id = product.getId();

        productService.deleteProduct(id);

        assertThrows(RuntimeException.class, () -> productService.getProductById(id));
    }

    @Test
    void shouldThrowException_WhenProductNotFound() {
        assertThrows(RuntimeException.class, () -> productService.getProductById("non-existent-id"));
    }
}