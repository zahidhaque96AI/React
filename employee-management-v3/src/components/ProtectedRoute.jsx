
import { Navigate } from "react-router-dom";

function ProtectedRoute({user, allowedRoles, children}) {

    // Is user logged
    if(!user) {
        return <Navigate to="/Login" replace />;
    }

    // is user authorised for flow
    if(!allowedRoles.includes(user.role)) {
        return <Navigate to="/unauthorized" replace />;
    }
console.log("Access granted");
    return children;
}

export default ProtectedRoute;