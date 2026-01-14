package com.cosmocats.marketplace.service;

import com.cosmocats.marketplace.domain.Product;
import com.cosmocats.marketplace.dto.ProductDTO;
import com.cosmocats.marketplace.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductMapper productMapper;
    private final Map<String, Product> productStore = new ConcurrentHashMap<>();

    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        product.setId(UUID.randomUUID().toString());
        productStore.put(product.getId(), product);
        return productMapper.toDto(product);
    }

    public List<ProductDTO> getAllProducts() {
        return productStore.values().stream()
                .map(productMapper::toDto)
                .toList();
    }

    public ProductDTO getProductById(String id) {
        Product product = productStore.get(id);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        return productMapper.toDto(product);
    }

    public ProductDTO updateProduct(String id, ProductDTO productDTO) {
        Product existingProduct = productStore.get(id);
        if (existingProduct == null) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productMapper.updateProductFromDto(productDTO, existingProduct);
        productStore.put(id, existingProduct);
        return productMapper.toDto(existingProduct);
    }

    public void deleteProduct(String id) {
        productStore.remove(id);
    }
}