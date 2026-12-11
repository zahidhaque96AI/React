
import { useState } from "react";

import {
    BrowserRouter,
    Routes,
    Route,
    Navigate
} from "react-router-dom";

import Login from "./components/Login";
import EmployeeList from "./components/EmployeeList";
import AddEmployee from "./components/AddEmployee";
import ProtectedRoute from "./components/ProtectedRoute";

function App() {

    // Initially, nobody is logged in
    const [user, setUser] = useState(null);

    // Called from Login.jsx
    const handleLogin = (role) => {

        setUser({
            username: role === "ADMIN" ? "Safia" : "John",
            role: role
        });

    };

    // Logout
    const handleLogout = () => {
        setUser(null);
    };

    return (

        <BrowserRouter>

            <h1>Employee Management Application</h1>

            {user && (
                <div>
                    <p>
                        Welcome {user.username} ({user.role})
                    </p>

                    <button onClick={handleLogout}>
                        Logout
                    </button>
                </div>
            )}

            <Routes>

                {/* Login Route */}
                <Route
                    path="/login"
                    element={
                        user
                            ? <Navigate to="/employees" replace />
                            : <Login onLogin={handleLogin} />
                    }
                />

                {/* Employee List: ADMIN and EMPLOYEE */}
                <Route
                    path="/employees"
                    element={
                        <ProtectedRoute
                            user={user}
                            allowedRoles={["ADMIN", "EMPLOYEE"]}
                        >
                            <EmployeeList />
                        </ProtectedRoute>
                    }
                />

                {/* Add Employee: ADMIN only */}
                <Route
                    path="/employees/add"
                    element={
                        <ProtectedRoute
                            user={user}
                            allowedRoles={["ADMIN"]}
                        >
                            <AddEmployee />
                        </ProtectedRoute>
                    }
                />

                {/* Unauthorized Page */}
                <Route
                    path="/unauthorized"
                    element={
                        <h2>
                            You don't have permission to access this page.
                        </h2>
                    }
                />

                {/* Default Route */}
                <Route
                    path="/"
                    element={
                        <Navigate to="/employees" replace />
                    }
                />

                {/* Unknown Routes */}
                <Route
                    path="*"
                    element={<h2>404 - Page Not Found</h2>}
                />

            </Routes>

        </BrowserRouter>
    );
}

export default App;
