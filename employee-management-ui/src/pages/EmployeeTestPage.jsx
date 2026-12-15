import { useState } from "react";
import { getEmployees } from "../api/employeeApi";
import { handleApiError } from "../api/errorHandler";

function EmployeeTestPage() {

    const [employees, setEmployees] = useState([]);
    const [error, setError] = useState("");

    async function handleGetEmployees() {

        try {
            setError("");

            const data = await getEmployees();

            setEmployees(data);

            console.log("Employees:", data);

        } catch (error) {

            const apiError = handleApiError(error);

            setError(apiError.message);
        }
    }

    return (
        <div>
            <h2>Employee API Test</h2>

            <button onClick={handleGetEmployees}>
                Get Employees
            </button>

            {error && <p>{error}</p>}

            <ul>
                {employees.map(employee => (
                    <li key={employee.id}>
                        {employee.name} - {employee.department}
                    </li>
                ))}
            </ul>
        </div>
    );
}

export default EmployeeTestPage;