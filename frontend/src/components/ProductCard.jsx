function ProductCard({ product, onAdd }) {

    return (
        <div className="product-card">

            <h3>{product.productName}</h3>

            <p>₹{product.price}</p>

            <p>
                Stock: {product.stockQuantity}
            </p>

            <button
                onClick={() => onAdd(product.productId)}
            >
                Add to Cart
            </button>

        </div>
    );
}

export default ProductCard;