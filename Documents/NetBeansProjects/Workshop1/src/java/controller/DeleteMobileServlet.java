package controller;
import dao.MobileDAO;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/DeleteMobileServlet")
public class DeleteMobileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if (Auth.check(req, res, 2) == null) return;
        String id = req.getParameter("mobileId"), kw = req.getParameter("txtSearch"), msg;
        try {
            MobileDAO dao = new MobileDAO();
            if (id == null || id.trim().isEmpty() || dao.getById(id.trim()) == null) msg = "Delete failed: mobile does not exist.";
            else msg = dao.delete(id.trim()) ? "Deleted " + id.trim() + " successfully." : "Delete failed.";
        } catch (Exception e) { msg = "System error: " + e.getMessage(); }
        res.sendRedirect("SearchMobileServlet?txtSearch=" + Auth.enc(kw == null ? "" : kw) + "&msg=" + Auth.enc(msg));
    }
}
