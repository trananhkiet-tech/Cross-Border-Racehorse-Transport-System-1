import './App.css'
import  Orchids from './components/Card/Orchids.jsx'
import ToggleTheme from "./components/Theme/ToggleTheme.jsx";
import { useContext } from "react";
import ThemeContext from "./context/Theme/ThemeContext.jsx";
import Navbar from "./components/Navbar/Navbar.jsx";
function App() {
    const { darkMode } = useContext(ThemeContext);

    return (
        <div className={darkMode ? "app dark" : "app light"}>

            <div className="header">
                <h1 className="titile">Orchids</h1>
                <Navbar />
                <ToggleTheme />
            </div>

            <Orchids />

        </div>
    )
}

export default App