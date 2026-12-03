package controller;
import dao.MobileDAO;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/UpdateMobileServlet")
public class UpdateMobileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if (Auth.check(req, res, 2) == null) return;
        String id = req.getParameter("mobileId"), kw = req.getParameter("txtSearch");
        String desc = req.getParameter("description"), sPrice = req.getParameter("price");
        String sQty = req.getParameter("quantity"), sNot = req.getParameter("notSale");
        String msg;
        try {
            desc = (desc == null) ? "" : desc.trim();
            if (id == null || new MobileDAO().getById(id.trim()) == null) msg = "Update failed: mobile does not exist.";
            else if (desc.isEmpty()) msg = "Update failed: description cannot be empty.";
            else if (desc.length() > 250) msg = "Update failed: description is at most 250 characters.";
            else if (!"0".equals(sNot) && !"1".equals(sNot)) msg = "Update failed: notSale must be 0 or 1.";
            else {
                float price; int qty;
                try { price = Float.parseFloat(sPrice.trim()); qty = Integer.parseInt(sQty.trim()); }
                catch (Exception e) { price = -1; qty = -1; }
                if (price < 0) msg = "Update failed: price must be a number >= 0.";
                else if (qty < 0) msg = "Update failed: quantity must be an integer >= 0.";
                else msg = new MobileDAO().update(id.trim(), price, desc, qty, "1".equals(sNot))
                        ? "Updated " + id.trim() + " successfully." : "Update failed.";
            }
        } catch (Exception e) { msg = "System error: " + e.getMessage(); }
        res.sendRedirect("SearchMobileServlet?txtSearch=" + Auth.enc(kw == null ? "" : kw) + "&msg=" + Auth.enc(msg));
    }
}
