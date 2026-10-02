import { useContext } from "react";
import AuthContext from "../../context/Auth/AuthContext.jsx";

function Navbar() {
    const { user, login, logout } = useContext(AuthContext);

    return (
        <nav>
          
            {user ? (
                <>
                    <span>Welcome, {user.username}</span>
                    <button onClick={logout}>Logout</button>
                </>
            ) : (
                <>
                    <span>Log in as Loc</span>
                    <button onClick={login}>Login</button>
                </>
            )}
        </nav>
    );
}

export default Navbar;