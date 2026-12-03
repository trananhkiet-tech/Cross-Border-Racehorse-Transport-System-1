package controller;
import dao.MobileDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/SearchByPriceServlet")
public class SearchByPriceServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (Auth.check(req, res, 0) == null) return;
        String sMin = req.getParameter("minPrice"), sMax = req.getParameter("maxPrice");
        if (sMin != null || sMax != null) {
            sMin = (sMin == null) ? "" : sMin.trim();
            sMax = (sMax == null) ? "" : sMax.trim();
            String err = null;
            float min = 0, max = 0;
            if (sMin.isEmpty()) err = "Min price cannot be empty.";
            else if (sMax.isEmpty()) err = "Max price cannot be empty.";
            else {
                try { min = Float.parseFloat(sMin); max = Float.parseFloat(sMax); }
                catch (NumberFormatException e) { err = "Min and max price must be numbers."; }
            }
            if (err == null && (min < 0 || max < 0)) err = "Price cannot be negative.";
            if (err == null && min > max) err = "Min price must be <= max price.";
            if (err != null) req.setAttribute("ERROR", err);
            else {
                try { req.setAttribute("LIST", new MobileDAO().searchByPrice(min, max)); }
                catch (Exception e) { req.setAttribute("ERROR", "System error: " + e.getMessage()); }
            }
        }
        req.getRequestDispatcher("user.jsp").forward(req, res);
    }
}
