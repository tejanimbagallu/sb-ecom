package com.ecommerce.project.service;

import com.ecommerce.project.model.Cart;

public interface CartService {

    Cart getCartByUserId(Long userId);

    Cart addProductToCart(
            Long userId,
            Long productId,
            Integer quantity
    );

    Cart updateCartItem(
            Long userId,
            Long productId,
            Integer quantity
    );

    void removeProductFromCart(
            Long userId,
            Long productId
    );

    void clearCart(Long userId);
}