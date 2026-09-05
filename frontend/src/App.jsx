import {
    BrowserRouter,
    Routes,
    Route,
    Link
} from "react-router-dom";

import Products from "./pages/Products";
import Cart from "./pages/Cart";
import Orders from "./pages/Orders";

function App() {

    return (
        <BrowserRouter>

            <nav>

                <Link to="/">
                    Products
                </Link>

                {" | "}

                <Link to="/cart">
                    Cart
                </Link>

                {" | "}

                <Link to="/orders">
                    Orders
                </Link>

            </nav>

            <Routes>

                <Route
                    path="/"
                    element={<Products />}
                />

                <Route
                    path="/cart"
                    element={<Cart />}
                />

                <Route
                    path="/orders"
                    element={<Orders />}
                />

            </Routes>

        </BrowserRouter>
    );
}

export default App;