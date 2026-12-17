
import { useAuth } from "../context/AuthContext";

import {
    getEmployees,
    createEmployee,
    updateEmployee,
    deleteEmployee
} from "../api/employeeApi";

import { handleApiError } from "../api/errorHandler";

import { useEffect, useState } from "react";

import EmployeeForm from "./EmployeeForm";


function EmployeePage() {

    const { user } = useAuth();

    // Check whether logged-in user is ADMIN
    const isAdmin = user.role === "ADMIN";


    // Employee list
    const [employees, setEmployees] = useState([]);

    // Loading and error states
    const [error, setError] = useState("");
    const [saving, setSaving] = useState(false);
    const [loading, setLoading] = useState(true);

    // Form management
    const [showForm, setShowForm] = useState(false);
    const [selectedEmployee, setSelectedEmployee] = useState(null);


    // Fetch employees when page loads
    useEffect(() => {

        async function fetchEmployees() {

            try {
                setLoading(true);
                setError("");

                const data = await getEmployees();

                setEmployees(data);

            } catch (error) {

                const apiError = handleApiError(error);
                setError(apiError.message);

            } finally {
                setLoading(false);
            }
        }

        fetchEmployees();

    }, []);


    // CREATE employee
    async function handleCreateEmployee(employee) {

        try {
            setSaving(true);
            setError("");

            // Send POST request
            await createEmployee(employee);

            // Fetch updated employee list
            const data = await getEmployees();
            setEmployees(data);

            // Close create form
            setShowForm(false);

        } catch (error) {

            const apiError = handleApiError(error);
            setError(apiError.message);

        } finally {
            setSaving(false);
        }
    }


    // UPDATE employee
    async function handleUpdateEmployee(employeeData) {

        try {
            setSaving(true);
            setError("");

            // Send PUT request
            await updateEmployee(
                selectedEmployee.id,
                employeeData
            );

            // Fetch updated employee list
            const data = await getEmployees();
            setEmployees(data);

            // Close update form
            setSelectedEmployee(null);

        } catch (error) {

            const apiError = handleApiError(error);
            setError(apiError.message);

        } finally {
            setSaving(false);
        }
    }

    // DELETE employee 
    async function handleDeleteEmployee(id) {

        // Ask for the confirmation
        const confirmed = window.confirm(
            "Are you sure you want to delete this employee?"
        );

        // Stop if the user click cancel
        if(!confirmed) {
            return;
        }
        
        try {

            setSaving(true);
            setError("");

            // Send DELETE request
            await deleteEmployee(id);

            // fetch updated records
            const data = await getEmployees();
            setEmployees(data);

        } catch(err) {

            const apiErr = handleApiError(err)
            setError(apiErr.message);

        } finally {

            setSaving(false)
        }
    }


    // Open Create form
    function handleAddClick() {

        setSelectedEmployee(null);
        setShowForm(true);
        setError("");
    }


    // Open Edit form
    function handleEditClick(employee) {

        setShowForm(false);
        setSelectedEmployee(employee);
        setError("");
    }


    return (
        <>

            <h1>Employee Management</h1>

            <p>Welcome, {user.username}</p>
            <p>Role: {user.role}</p>


            {/* ADMIN-only functionality */}
            {isAdmin && (

                <div>

                    <button
                        onClick={handleAddClick}
                        disabled={
                            showForm ||
                            selectedEmployee !== null
                        }
                    >
                        Add Employee
                    </button>


                    {/* CREATE form */}
                    {showForm && (

                        <EmployeeForm
                            employee={null}
                            onSave={handleCreateEmployee}
                            onCancel={() => setShowForm(false)}
                            saving={saving}
                        />

                    )}


                    {/* UPDATE form */}
                    {selectedEmployee && (

                        <EmployeeForm
                            employee={selectedEmployee}
                            onSave={handleUpdateEmployee}
                            onCancel={() => setSelectedEmployee(null)}
                            saving={saving}
                        />

                    )}

                </div>

            )}


            <h3>Employee List</h3>


            {/* Loading */}
            {loading && (
                <p>Loading employees...</p>
            )}


            {/* Error */}
            {error && (
                <p style={{ color: "red" }}>
                    {error}
                </p>
            )}


            {/* Employee table */}
            {!loading && !error && (

                employees.length === 0 ? (

                    <p>No employees found.</p>

                ) : (

                    <table border="1" cellPadding="10">

                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Department</th>
                                <th>Actions</th>
                                
                            </tr>
                        </thead>


                        <tbody>

                            {employees.map(employee => (

                                <tr key={employee.id}>

                                    <td>{employee.id}</td>

                                    <td>{employee.name}</td>

                                    <td>{employee.department}</td>

                                    <td>

                                        {isAdmin && (
                                            <>
                                                <button
                                                    onClick={() =>
                                                        handleEditClick(employee)
                                                    }
                                                    disabled={saving}
                                                >
                                                    Edit
                                                </button>

                                                <button
                                                    onClick={() => 
                                                        handleDeleteEmployee(employee.id)}
                                                    disabled={saving}
                                                >
                                                    Delete
                                                </button>
                                            </>
                                        )}

                                    </td>

                                </tr>

                            ))}

                        </tbody>

                    </table>

                )

            )}

        </>

    );
}

export default EmployeePage;
