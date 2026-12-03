package controller;
import dao.OrderDAO;
import dto.*;
import java.io.IOException;
import java.util.Map;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        User u = Auth.check(req, res, 0);
        if (u == null) return;
        @SuppressWarnings("unchecked")
        Map<String, CartItem> cart = (Map<String, CartItem>) req.getSession().getAttribute("CART");
        String msg;
        if (cart == null || cart.isEmpty()) msg = "Your cart is empty.";
        else {
            try {
                int orderId = new OrderDAO().save(u.getUserId(), cart.values());
                req.getSession().removeAttribute("CART");
                msg = "Order #" + orderId + " saved successfully.";
            } catch (Exception e) { msg = "Checkout failed: " + e.getMessage(); }
        }
        res.sendRedirect("ViewCartServlet?msg=" + Auth.enc(msg));
    }
}
