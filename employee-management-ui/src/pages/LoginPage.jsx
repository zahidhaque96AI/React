
import { useState } from "react";
import { login } from "../api/authApi";
import { handleApiError } from "../api/errorHandler";
import { saveToken } from "../api/tokenService";

function LoginPage() {

    const [username, setUsername] = useState("admin");
    const [password, setPassword] = useState("admin123");

    const [loginResult, setLoginResult] = useState(null);
    const [errorMessage, setErrorMessage] = useState("");

    async function handleLogin(event) {
        
        event.preventDefault();

        setLoginResult(null);
        setErrorMessage("");

        try {
            const response = await login({
                username,
                password
            });

            {/* save JWT token to the session */}
            saveToken(response.token);

            setLoginResult(response);

        } catch (error) {

            const apiError = handleApiError(error);
            setErrorMessage(apiError.message);
        }
    }

    return (
        <div>
            <h2>Login API Test</h2>

            <form onSubmit={handleLogin}>

                <div>
                    <label>Username</label>
                    <input
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                    />
                </div>

                <div>
                    <label>Password</label>
                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                </div>

                <button type="submit">
                    Login
                </button>

            </form>

            {errorMessage && (
                <p style={{ color: "red" }}>
                    {errorMessage}
                </p>
            )}

            {loginResult && (
                <div>
                    <h3>Login Successful</h3>
                    <p>Username: {loginResult.username}</p>
                    <p>Role: {loginResult.role}</p>
                    <p>Token Type: {loginResult.tokenType}</p>
                    <p>JWT Received: {Boolean(loginResult.token) ? "Yes" : "No"}</p>
                </div>
            )}

        </div>
    );
}

export default LoginPage;
