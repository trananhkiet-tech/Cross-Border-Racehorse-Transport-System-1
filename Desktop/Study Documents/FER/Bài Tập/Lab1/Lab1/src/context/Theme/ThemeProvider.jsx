import {useState} from "react";
import ThemeContext from "./ThemeContext.jsx";
function ThemeProvider ({children}){
    const [darkMode,setDarkMode] = useState(false);
    const toggle = () =>{
        setDarkMode(!darkMode);
    }
    return(
        <ThemeContext.Provider value={{darkMode,toggle}}>{children}</ThemeContext.Provider>
    )
}export default ThemeProvider