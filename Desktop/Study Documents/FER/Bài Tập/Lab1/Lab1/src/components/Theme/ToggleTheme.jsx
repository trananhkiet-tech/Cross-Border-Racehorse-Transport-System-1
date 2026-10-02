import {useContext} from "react";
import ThemeContext from "../../context/Theme/ThemeContext.jsx";
import {Button} from "react-bootstrap";

function ToggleTheme(){
    const {darkMode , toggle} = useContext(ThemeContext);
    return(
        <Button onClick={toggle}>
            {darkMode?"Light Mode" : " Dark Mode"}
        </Button>
    )
}
export default ToggleTheme