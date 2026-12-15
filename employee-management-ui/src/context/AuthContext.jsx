import {
    createContext,
    useContext,
    useState
} from "react";

import { login as loginApi } from "../api/authApi";

import {
    saveToken,
    getToken,
    removeToken
} from "../api/tokenService";


const AuthContext = createContext(null);


function getStoredUser() {

    const token = getToken();

    if (!token) {
        return null;
    }

    const storedUser = sessionStorage.getItem("current_user");

    if (!storedUser) {
        return null;
    }

    try {
        return JSON.parse(storedUser);
    } catch {
        return null;
    }
}


export function AuthProvider({ children }) {

    const [user, setUser] = useState(getStoredUser);

    const isAuthenticated = Boolean(user && getToken());


    async function login(credentials) {

        const response = await loginApi(credentials);

        // Store JWT
        saveToken(response.token);

        // Store logged-in user details
        const loggedInUser = {
            username: response.username,
            role: response.role
        };

        sessionStorage.setItem(
            "current_user",
            JSON.stringify(loggedInUser)
        );

        // Update React authentication state
        setUser(loggedInUser);

        return response;
    }


    function logout() {

        // Remove JWT
        removeToken();

        // Remove user details
        sessionStorage.removeItem("current_user");

        // Reset React state
        setUser(null);
    }


    return (

        <AuthContext.Provider
            value={{
                user,
                isAuthenticated,
                login,
                logout
            }}
        >
            {children}
        </AuthContext.Provider>
        
    );
}


export function useAuth() {

    const context = useContext(AuthContext);

    if (context === null) {
        throw new Error(
            "useAuth must be used inside an AuthProvider"
        );
    }

    return context;
}