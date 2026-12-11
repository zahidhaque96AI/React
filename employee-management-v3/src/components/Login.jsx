
import { useNavigate } from "react-router-dom";

function Login({onLogin}) {

    const navigate = useNavigate();

    const handleLogin = (role) => {
        onLogin(role);
        navigate("/employees")
    }

    return (
        <div>
            <h2>Login Page</h2>
            <button onClick={() => handleLogin("ADMIN")}>Login as Admin</button>
            <button onClick={() => handleLogin("EMPLOYEE")}>Login as Employee</button>
            <button onClick={() => handleLogin("HR")}>Login as HR</button>
        </div>
    )
}

export default Login;