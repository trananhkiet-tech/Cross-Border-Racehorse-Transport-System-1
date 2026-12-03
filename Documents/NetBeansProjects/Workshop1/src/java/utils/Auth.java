package utils;
import dto.User;
import java.io.IOException;
import java.net.URLEncoder;
import javax.servlet.http.*;

public class Auth {
    /** Returns the logged-in user if he has the required role, otherwise redirects to login and returns null. */
    public static User check(HttpServletRequest req, HttpServletResponse res, int role) throws IOException {
        HttpSession s = req.getSession(false);
        User u = (s == null) ? null : (User) s.getAttribute("USER");
        if (u == null || u.getRole() != role) {
            res.sendRedirect(req.getContextPath() + "/login.jsp?error=" + enc("Please login first (session expired or no permission)."));
            return null;
        }
        return u;
    }
    public static String enc(String s) {
        try { return URLEncoder.encode(s, "UTF-8"); } catch (Exception e) { return ""; }
    }
}
