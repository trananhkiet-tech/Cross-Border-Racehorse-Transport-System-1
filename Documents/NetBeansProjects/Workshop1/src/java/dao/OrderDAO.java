package dao;
import dto.CartItem;
import java.sql.*;
import java.util.Collection;
import utils.DBContext;

public class OrderDAO {
    /** Saves the cart as an order (tbl_Order + tbl_OrderDetail) and reduces stock, all in one transaction. */
    public int save(String userId, Collection<CartItem> items) throws Exception {
        try (Connection c = DBContext.getConnection()) {
            c.setAutoCommit(false);
            try {
                float total = 0;
                for (CartItem i : items) total += i.getSubtotal();
                int orderId;
                try (PreparedStatement ps = c.prepareStatement("INSERT INTO tbl_Order(userId, total) VALUES(?,?)", Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, userId); ps.setFloat(2, total); ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) { rs.next(); orderId = rs.getInt(1); }
                }
                for (CartItem i : items) {
                    try (PreparedStatement ps = c.prepareStatement("UPDATE tbl_Mobile SET quantity = quantity - ? WHERE mobileId = ? AND notSale = 0 AND quantity >= ?")) {
                        ps.setInt(1, i.getQuantity()); ps.setString(2, i.getMobileId()); ps.setInt(3, i.getQuantity());
                        if (ps.executeUpdate() == 0) throw new Exception("Not enough stock or not for sale: " + i.getMobileName());
                    }
                    try (PreparedStatement ps = c.prepareStatement("INSERT INTO tbl_OrderDetail(orderId, mobileId, quantity, price) VALUES(?,?,?,?)")) {
                        ps.setInt(1, orderId); ps.setString(2, i.getMobileId()); ps.setInt(3, i.getQuantity()); ps.setFloat(4, i.getPrice());
                        ps.executeUpdate();
                    }
                }
                c.commit();
                return orderId;
            } catch (Exception e) { c.rollback(); throw e; }
        }
    }
}
