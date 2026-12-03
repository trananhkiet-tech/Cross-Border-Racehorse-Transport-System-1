package controller;
import dao.MobileDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/SearchMobileServlet")
public class SearchMobileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (Auth.check(req, res, 2) == null) return;
        String kw = req.getParameter("txtSearch");
        kw = (kw == null) ? "" : kw.trim();
        try {
            req.setAttribute("LIST", new MobileDAO().search(kw));
        } catch (Exception e) { req.setAttribute("ERROR", "System error: " + e.getMessage()); }
        req.getRequestDispatcher("staff.jsp").forward(req, res);
    }
}
