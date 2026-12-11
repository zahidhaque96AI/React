import { useState } from "react";
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";

import Login from "./components/Login"
import ProtectedRoute from "./components/ProtectedRoute"
import EmployeeDetails from "./components/EmployeeDetails";
import EmployeeList from "./components/EmployeeList";
import AddEmployee from "./components/AddEmployee";


function App() {
  
      const [isAuthenticated, setIsAuthenticated] = useState(false);
    
      const handleLogin = () => {
        setIsAuthenticated(true);
      }

      const handleLogout = () => {
        setIsAuthenticated(false)
      }     

  return (
    <BrowserRouter>

      <h1>Employee Management Application</h1>
      
       {isAuthenticated && (
            <button onClick={handleLogout}>Logout</button>
        )}

      <Routes>
              
        {/* Public Route */}
        <Route path="/login" element={<Login onLogin={handleLogin} />} />

        <Route path="/employees" element={<EmployeeList />} />
        <Route path="/employees/:id" element={<EmployeeDetails />} />
        <Route path="/employees/add" element={<AddEmployee />} />

      </Routes>

    </BrowserRouter>
  );
}

export default App;
