
import { useAuth } from "../context/AuthContext";

function EmployeePage() {

    const {user} = useAuth();

    return (
        <>
            <h1>Employee Management</h1>
            <p>Welcome, {user.username}</p>
            <p>Role: {user.role}</p>
        </>
    );
}

export default EmployeePage;