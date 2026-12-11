
import { useNavigate } from "react-router-dom";

function Login({onLogin}) {

    const navigate = useNavigate();

    const handleLogin = () => {

        onLogin();
        navigate("/employees");
    }

    return (
        <div>
            <h2> Login Page</h2>
            <button onClick={handleLogin}>Login</button>
        </div>
    )
}

export default Login;