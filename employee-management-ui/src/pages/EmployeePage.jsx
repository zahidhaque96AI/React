
import { useAuth } from "../context/AuthContext";
import { getEmployees } from "../api/employeeApi";
import { handleApiError } from "../api/errorHandler";
import { useEffect, useState } from "react";

function EmployeePage() {

    const {user} = useAuth();

    // checked if the logged in user is Admin or Employee
    const isAdmin = user.role === "ADMIN";

    const [employees, setEmployees] = useState([])
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(true);

    useEffect( () => {
        console.log("Zahid UseEffect")
        // fetch all records
        async function fetchEmployees() {
            try {
                console.log("ZAHDI")
                setLoading(true);
                setError("");

                const data = await getEmployees();
                setEmployees(data)
            } catch (error) {
                const apiError = handleApiError(error);
                setError(apiError.message)
            } finally {
                setLoading(false);
            }
        }
        
        fetchEmployees()
    }, [])

    return (
        <>
            <h1>Employee Management</h1>

            <p>Welcome, {user.username}</p>
            <p>Role: {user.role}</p>

            { isAdmin && (
                <button>Add Employee</button>
            )}

            <h3>Employee List</h3>

             {loading && <p>Loading employees...</p>}

             {error && (
                <p style={{ color: "red" }}>
                    {error}
                </p>
            )}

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
                            </tr>
                        </thead>

                        <tbody>
                            {employees.map(employee => (
                                <tr key={employee.id}>
                                    <td>{employee.id}</td>
                                    <td>{employee.name}</td>
                                    <td>{employee.department}</td>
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