package controller;
import dto.CartItem;
import java.io.IOException;
import java.util.Map;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/RemoveFromCartServlet")
public class RemoveFromCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if (Auth.check(req, res, 0) == null) return;
        String id = req.getParameter("mobileId"), msg;
        @SuppressWarnings("unchecked")
        Map<String, CartItem> cart = (Map<String, CartItem>) req.getSession().getAttribute("CART");
        if (cart == null || id == null || cart.remove(id) == null) msg = "Invalid cart item.";
        else msg = "Removed " + id + " from cart.";
        res.sendRedirect("ViewCartServlet?msg=" + Auth.enc(msg));
    }
}
