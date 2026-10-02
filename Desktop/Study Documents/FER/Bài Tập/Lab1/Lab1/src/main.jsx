import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import 'bootstrap/dist/css/bootstrap.min.css';
import ThemeProvider from "./context/Theme/ThemeProvider.jsx";
import AuthProvider from "./context/Auth/AuthProvider.jsx";

createRoot(document.getElementById('root')).render(
  <StrictMode>
      <ThemeProvider><AuthProvider>
         <App /></AuthProvider></ThemeProvider>

  </StrictMode>,
)
