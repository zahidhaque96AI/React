import { BrowserRouter, Routes, Route } from "react-router-dom";

import EmployeeDetails from "./components/EmployeeDetails";
import EmployeeList from "./components/EmployeeList";
import AddEmployee from "./components/AddEmployee";
import Navbar from "./components/Navbar";

function App() {
  return (
    <BrowserRouter>

      <h1>Employee Management Application</h1>
      <Navbar />

      <Routes>
        <Route path="/employees" element={<EmployeeList />} />
        <Route path="/employees/:id" element={<EmployeeDetails />} />
        <Route path="/employees/add" element={<AddEmployee />} />

      </Routes>

    </BrowserRouter>
  );
}

export default App;
