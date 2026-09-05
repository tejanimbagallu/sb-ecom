import { useEffect, useState } from "react";
import { getCart } from "../services/api";

function Cart() {

    const [cart, setCart] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {

        getCart()
            .then(data => {
                setCart(data);
            })
            .catch(error => {
                console.error(error);
            })
            .finally(() => {
                setLoading(false);
            });

    }, []);

    if (loading) {
        return <h2>Loading cart...</h2>;
    }

    if (!cart) {
        return <h2>Cart not found</h2>;
    }

    return (
        <div>

            <h1>My Cart</h1>

            {cart.cartItems?.length === 0 ? (

                <h2>Your cart is empty</h2>

            ) : (

                cart.cartItems?.map(item => (

                    <div key={item.cartItemId}>

                        <h3>
                            {item.product.productName}
                        </h3>

                        <p>
                            Price: ₹{item.product.price}
                        </p>

                        <p>
                            Quantity: {item.quantity}
                        </p>

                    </div>

                ))

            )}

        </div>
    );
}

export default Cart;