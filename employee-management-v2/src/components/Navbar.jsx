
import { Link } from "react-router-dom";

function Navbar() {

    return (
        <>
            <nav>
                <Link to="/employees">Employee List</Link>
                {" | "}
                <Link to="/employees/add">Add Employee</Link>
            </nav>
        </>
    );
}

export default Navbar;