package com.cosmocats.marketplace.repository;

import com.cosmocats.marketplace.domain.Product;
import com.cosmocats.marketplace.repository.projection.ProductReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT p.name as name, p.price as price FROM Product p WHERE p.price > :minPrice ORDER BY p.price DESC")
    List<ProductReport> findProductsMoreExpensiveThan(BigDecimal minPrice);
}