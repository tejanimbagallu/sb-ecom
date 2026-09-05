package com.ecommerce.project.repositories;

import com.ecommerce.project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Query("""
         SELECT p FROM Product p
         WHERE p.category.categoryId = :categoryId
         AND p.price BETWEEN :minPrice AND :maxPrice
     """)
    List<Product> searchProducts(
            @Param("categoryId") Long categoryId,
            @Param("minPrice")BigDecimal minPrice,
            @Param("maxPrice")BigDecimal maxPrice
    );
}