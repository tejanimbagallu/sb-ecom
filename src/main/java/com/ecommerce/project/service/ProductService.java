package com.ecommerce.project.service;

import com.ecommerce.project.model.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getProductById(Long productId);

    Product createProduct(Product product);

    Product updateProduct(Long productId, Product product);

    void deleteProduct(Long productId);

    List<Product> searchProducts(Long categoryId, BigDecimal minPrice,BigDecimal maxPrice);
}