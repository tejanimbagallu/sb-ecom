const BASE_URL = "http://localhost:8080/api";

export const USER_ID = 1;

export async function getProducts() {
    const response = await fetch(
        `${BASE_URL}/public/products`
    );

    if (!response.ok) {
        throw new Error("Failed to fetch products");
    }

    return response.json();
}

export async function addToCart(productId, quantity) {
    const response = await fetch(
        `${BASE_URL}/public/users/${USER_ID}/cart/products/${productId}?quantity=${quantity}`,
        {
            method: "POST"
        }
    );

    if (!response.ok) {
        throw new Error("Failed to add product to cart");
    }

    return response.json();
}

export async function getCart() {
    const response = await fetch(
        `${BASE_URL}/public/users/${USER_ID}/cart`
    );

    if (!response.ok) {
        throw new Error("Failed to fetch cart");
    }

    return response.json();
}

export async function updateCartItem(productId, quantity) {
    const response = await fetch(
        `${BASE_URL}/public/users/${USER_ID}/cart/products/${productId}?quantity=${quantity}`,
        {
            method: "PUT"
        }
    );

    if (!response.ok) {
        throw new Error("Failed to update cart");
    }

    return response.json();
}

export async function removeFromCart(productId) {
    const response = await fetch(
        `${BASE_URL}/public/users/${USER_ID}/cart/products/${productId}`,
        {
            method: "DELETE"
        }
    );

    if (!response.ok) {
        throw new Error("Failed to remove product");
    }

    return response.text();
}

export async function getOrders() {
    const response = await fetch(
        `${BASE_URL}/public/users/${USER_ID}/orders`
    );

    if (!response.ok) {
        throw new Error("Failed to fetch orders");
    }

    return response.json();
}