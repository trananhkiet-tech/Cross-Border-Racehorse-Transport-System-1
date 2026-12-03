package controller;
import dto.CartItem;
import java.io.IOException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import utils.Auth;

@WebServlet("/ViewCartServlet")
public class ViewCartServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (Auth.check(req, res, 0) == null) return;
        @SuppressWarnings("unchecked")
        Map<String, CartItem> cart = (Map<String, CartItem>) req.getSession().getAttribute("CART");
        float total = 0;
        if (cart != null) for (CartItem i : cart.values()) total += i.getSubtotal();
        req.setAttribute("ITEMS", cart == null ? new ArrayList<CartItem>() : cart.values());
        req.setAttribute("TOTAL", total);
        req.getRequestDispatcher("cart.jsp").forward(req, res);
    }
}
