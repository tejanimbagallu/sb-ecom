package com.ecommerce.project.controller;

import com.ecommerce.project.model.Cart;
import com.ecommerce.project.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/public/users/{userId}/cart")
    public ResponseEntity<Cart> getCart(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                cartService.getCartByUserId(userId)
        );
    }

    @PostMapping("/public/users/{userId}/cart/products/{productId}")
    public ResponseEntity<Cart> addProductToCart(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return ResponseEntity.ok(
                cartService.addProductToCart(
                        userId,
                        productId,
                        quantity
                )
        );
    }

    @PutMapping("/public/users/{userId}/cart/products/{productId}")
    public ResponseEntity<Cart> updateCartItem(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return ResponseEntity.ok(
                cartService.updateCartItem(
                        userId,
                        productId,
                        quantity
                )
        );
    }

    @DeleteMapping("/public/users/{userId}/cart/products/{productId}")
    public ResponseEntity<String> removeProductFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        cartService.removeProductFromCart(
                userId,
                productId
        );

        return ResponseEntity.ok(
                "Product removed from cart"
        );
    }

    @DeleteMapping("/public/users/{userId}/cart")
    public ResponseEntity<String> clearCart(
            @PathVariable Long userId) {

        cartService.clearCart(userId);

        return ResponseEntity.ok(
                "Cart cleared successfully"
        );
    }
}