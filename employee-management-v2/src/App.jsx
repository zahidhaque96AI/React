
import { useState } from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";

import Login from "./components/Login";
import EmployeeList from "./components/EmployeeList";
import EmployeeDetails from "./components/EmployeeDetails";
import AddEmployee from "./components/AddEmployee";
import Navbar from "./components/Navbar";
import ProtectedRoute from "./components/ProtectedRoute";

function App() {

    const [isAuthenticated, setIsAuthenticated] = useState(false);

    const handleLogin = () => {
        setIsAuthenticated(true);
    }

    const handleLogout = () => {
        setIsAuthenticated(false);
    }


  
    return (
    <BrowserRouter>

        <h1>Employee Management Application</h1>
        {/*<Navbar />*/}

        {isAuthenticated && (
            <button onClick={handleLogout}>Logout</button>
        )}

        <Routes>

             {/* Public Route */}
             <Route path="/login" element={<Login onLogin={handleLogin} />} />

            {/* Protected Route */}
            <Route path="/employees" element={
                <ProtectedRoute isAuthenticated={isAuthenticated}>
                    <EmployeeList />
                </ProtectedRoute>
                } 
            />
            <Route path="/employees/add" element={<AddEmployee />} />
            <Route path="/employees/:id" element={<EmployeeDetails />} />
        </Routes>
    
    </BrowserRouter>
    );
}

export default App;
