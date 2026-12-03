package controller;
import dao.MobileDAO;
import dto.*;
import java.io.IOException;
import java.util.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if (Auth.check(req, res, 0) == null) return;
        String id = req.getParameter("mobileId"), sQty = req.getParameter("quantity");
        String min = req.getParameter("minPrice"), max = req.getParameter("maxPrice"), msg;
        try {
            int qty = Integer.parseInt(sQty.trim());
            Mobile m = (id == null) ? null : new MobileDAO().getById(id.trim());
            HttpSession session = req.getSession();
            @SuppressWarnings("unchecked")
            Map<String, CartItem> cart = (Map<String, CartItem>) session.getAttribute("CART");
            if (cart == null) cart = new LinkedHashMap<>();
            int inCart = (m != null && cart.containsKey(m.getMobileId())) ? cart.get(m.getMobileId()).getQuantity() : 0;
            if (m == null) msg = "Mobile does not exist.";
            else if (m.isNotSale()) msg = m.getMobileName() + " is not for sale.";
            else if (m.getQuantity() <= 0) msg = m.getMobileName() + " is out of stock.";
            else if (qty <= 0) msg = "Quantity must be greater than 0.";
            else if (qty + inCart > m.getQuantity()) msg = "Only " + m.getQuantity() + " in stock (" + inCart + " already in your cart).";
            else {
                if (inCart > 0) cart.get(m.getMobileId()).setQuantity(inCart + qty);
                else cart.put(m.getMobileId(), new CartItem(m.getMobileId(), m.getMobileName(), m.getPrice(), qty));
                session.setAttribute("CART", cart);
                msg = "Added " + qty + " x " + m.getMobileName() + " to cart.";
            }
        } catch (NumberFormatException e) { msg = "Quantity must be an integer.";
        } catch (Exception e) { msg = "System error: " + e.getMessage(); }
        res.sendRedirect("SearchByPriceServlet?minPrice=" + Auth.enc(min == null ? "" : min)
                + "&maxPrice=" + Auth.enc(max == null ? "" : max) + "&msg=" + Auth.enc(msg));
    }
}
