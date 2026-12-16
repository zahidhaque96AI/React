
import { useState } from "react";

import { useAuth } from "../context/AuthContext";
import { handleApiError } from "../api/errorHandler";
import Navbar from "../components/Navbar";

import { useNavigate } from "react-router-dom";


function LoginPage() {

    const { login, user, isAuthenticated } = useAuth();

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");

    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);

    const navigate = useNavigate();

    async function handleLogin(event) {

        event.preventDefault();

        try {

            setError("");
            setLoading(true);

            const response = await login({
                username,
                password
            });

            console.log("Login successful:", response);
            navigate("/employees")

        } catch (error) {

            const apiError = handleApiError(error);

            setError(apiError.message);

        } finally {

            setLoading(false);
        }
    }

    return (
        <div>
            
            <Navbar />

            {isAuthenticated ? (

                <div>
                    <h3>Login Successful!</h3>

                    <p>Username: {user.username}</p>
                    <p>Role: {user.role}</p>
                </div>

            ) : (

                <form onSubmit={handleLogin}>

                    <div>
                        <label>Username</label>

                        <input
                            type="text"
                            value={username}
                            onChange={(event) =>
                                setUsername(event.target.value)
                            }
                            required
                        />
                    </div>

                    <br />

                    <div>
                        <label>Password</label>

                        <input
                            type="password"
                            value={password}
                            onChange={(event) =>
                                setPassword(event.target.value)
                            }
                            required
                        />
                    </div>

                    <br />

                    <button type="submit" disabled={loading}>
                        {loading ? "Logging in..." : "Login"}
                    </button>

                    {error && (
                        <p style={{ color: "red" }}>
                            {error}
                        </p>
                    )}

                </form>
            )}
        </div>
    );
}

export default LoginPage;
