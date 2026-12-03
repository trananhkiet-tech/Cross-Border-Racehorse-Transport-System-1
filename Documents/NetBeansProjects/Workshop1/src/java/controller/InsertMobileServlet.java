package controller;
import dao.MobileDAO;
import dto.Mobile;
import java.io.IOException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/InsertMobileServlet")
public class InsertMobileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (Auth.check(req, res, 2) == null) return;
        String id = t(req, "mobileId"), name = t(req, "mobileName"), desc = t(req, "description");
        String sPrice = t(req, "price"), sYear = t(req, "yearOfProduction"), sQty = t(req, "quantity"), sNot = t(req, "notSale");
        List<String> errors = new ArrayList<>();
        if (id.isEmpty()) errors.add("Mobile ID cannot be empty.");
        else if (id.length() > 10) errors.add("Mobile ID is at most 10 characters.");
        if (name.isEmpty()) errors.add("Mobile name cannot be empty.");
        else if (name.length() > 20) errors.add("Mobile name is at most 20 characters.");
        if (desc.isEmpty()) errors.add("Description cannot be empty.");
        else if (desc.length() > 250) errors.add("Description is at most 250 characters.");
        float price = 0; int year = 0, qty = 0;
        try { price = Float.parseFloat(sPrice); if (price < 0) errors.add("Price must be >= 0."); }
        catch (Exception e) { errors.add("Price must be a number."); }
        try {
            year = Integer.parseInt(sYear);
            int now = Calendar.getInstance().get(Calendar.YEAR);
            if (year < 1990 || year > now) errors.add("Year of production must be between 1990 and " + now + ".");
        } catch (Exception e) { errors.add("Year of production must be an integer."); }
        try { qty = Integer.parseInt(sQty); if (qty < 0) errors.add("Quantity must be >= 0."); }
        catch (Exception e) { errors.add("Quantity must be an integer."); }
        if (!"0".equals(sNot) && !"1".equals(sNot)) errors.add("Not sale must be 0 or 1.");
        try {
            MobileDAO dao = new MobileDAO();
            if (errors.isEmpty() && dao.getById(id) != null) errors.add("Mobile ID already exists.");
            if (errors.isEmpty()) {
                dao.insert(new Mobile(id, desc, price, name, year, qty, "1".equals(sNot)));
                res.sendRedirect("SearchMobileServlet?txtSearch=" + Auth.enc(id) + "&msg=" + Auth.enc("Inserted " + id + " successfully."));
                return;
            }
        } catch (Exception e) { errors.add("System error: " + e.getMessage()); }
        req.setAttribute("ERRORS", errors);
        req.getRequestDispatcher("insertMobile.jsp").forward(req, res);
    }
    private String t(HttpServletRequest r, String n) { String v = r.getParameter(n); return v == null ? "" : v.trim(); }
}
