package controller;
import dao.UserDAO;
import dto.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.sendRedirect("login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String id = req.getParameter("userId"), pw = req.getParameter("password");
        id = (id == null) ? "" : id.trim();
        pw = (pw == null) ? "" : pw.trim();
        String err = null;
        if (id.isEmpty()) err = "User ID cannot be empty.";
        else if (pw.isEmpty()) err = "Password cannot be empty.";
        else if (!pw.matches("\\d{1,9}")) err = "Password must be a number.";
        if (err == null) {
            try {
                User u = new UserDAO().getById(id);
                if (u == null) err = "Account does not exist.";
                else if (u.getPassword() != Integer.parseInt(pw)) err = "Incorrect password.";
                else if (u.getRole() != 0 && u.getRole() != 2) err = "This role has no function in this application.";
                else {
                    HttpSession old = req.getSession(false);
                    if (old != null) old.invalidate();
                    u.setPassword(0); // do not keep password in session
                    req.getSession(true).setAttribute("USER", u);
                    res.sendRedirect(u.getRole() == 2 ? "SearchMobileServlet" : "user.jsp");
                    return;
                }
            } catch (Exception e) { err = "System error: " + e.getMessage(); }
        }
        req.setAttribute("ERROR", err);
        req.getRequestDispatcher("login.jsp").forward(req, res);
    }
}
