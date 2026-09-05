import { useEffect, useState } from "react";
import {
    getProducts,
    addToCart
} from "../services/api";

import ProductCard from "../components/ProductCard";

function Products() {

    const [products, setProducts] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {

        getProducts()
            .then(data => {
                setProducts(data);
            })
            .catch(error => {
                console.error(error);
            })
            .finally(() => {
                setLoading(false);
            });

    }, []);

    async function handleAddToCart(productId) {

        try {

            await addToCart(productId, 1);

            alert("Product added to cart");

        } catch (error) {

            console.error(error);
            alert("Failed to add product");

        }
    }

    if (loading) {
        return <h2>Loading products...</h2>;
    }

    return (
        <div>

            <h1>Products</h1>

            {products.map(product => (

                <ProductCard
                    key={product.productId}
                    product={product}
                    onAdd={handleAddToCart}
                />

            ))}

        </div>
    );
}

export default Products;