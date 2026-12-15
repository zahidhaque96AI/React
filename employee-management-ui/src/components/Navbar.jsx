import { useAuth } from "../context/AuthContext";

function Navbar() {

    const { user, isAuthenticated, logout } = useAuth();

    return (
        <nav>
            <h2>Employee Management</h2>

            {isAuthenticated && (
                <div>
                    <span>
                        Welcome, {user.username} ({user.role})
                    </span>

                    <button onClick={logout}>
                        Logout
                    </button>
                </div>
            )}
        </nav>
    );
}

export default Navbar;