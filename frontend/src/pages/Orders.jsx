import { useEffect, useState } from "react";
import { getOrders } from "../services/api";

function Orders() {

    const [orders, setOrders] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {

        getOrders()
            .then(data => {
                setOrders(data);
            })
            .catch(error => {
                console.error(error);
                setError("Failed to load orders");
            })
            .finally(() => {
                setLoading(false);
            });

    }, []);

    if (loading) {
        return <h2>Loading orders...</h2>;
    }

    if (error) {
        return <h2>{error}</h2>;
    }

    if (orders.length === 0) {
        return <h2>No orders found</h2>;
    }

    return (
        <div>

            <h1>My Orders</h1>

            {orders.map(order => (

                <div
                    key={order.orderId}
                    className="order-card"
                >

                    <h2>
                        Order #{order.orderId}
                    </h2>

                    <p>
                        Status: {order.status}
                    </p>

                    <p>
                        Total: ₹{order.totalAmount}
                    </p>

                    <p>
                        Date: {order.createdAt}
                    </p>

                    <h3>Items</h3>

                    {order.orderItems?.map(item => (

                        <div
                            key={item.orderItemId}
                            className="order-item"
                        >

                            <p>
                                Product:{" "}
                                {item.product.productName}
                            </p>

                            <p>
                                Quantity: {item.quantity}
                            </p>

                            <p>
                                Price: ₹{item.price}
                            </p>

                        </div>

                    ))}

                </div>

            ))}

        </div>
    );
}

export default Orders;