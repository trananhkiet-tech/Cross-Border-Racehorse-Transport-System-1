package dao;
import dto.Mobile;
import java.sql.*;
import java.util.*;
import utils.DBContext;

public class MobileDAO {
    private static final String COLS = "mobileId, description, price, mobileName, yearOfProduction, quantity, notSale";

    private Mobile map(ResultSet rs) throws SQLException {
        return new Mobile(rs.getString(1), rs.getString(2), (float) rs.getDouble(3), rs.getString(4),
                rs.getInt(5), rs.getInt(6), rs.getBoolean(7));
    }

    /** Staff search: by id OR name (partial match). Empty keyword returns all. */
    public List<Mobile> search(String kw) throws Exception {
        List<Mobile> list = new ArrayList<>();
        String sql = "SELECT " + COLS + " FROM tbl_Mobile WHERE mobileId LIKE ? OR mobileName LIKE ? ORDER BY mobileId";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + kw + "%"); ps.setString(2, "%" + kw + "%");
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) list.add(map(rs)); }
        }
        return list;
    }

    /** User search: price in [min, max]. */
    public List<Mobile> searchByPrice(float min, float max) throws Exception {
        List<Mobile> list = new ArrayList<>();
        String sql = "SELECT " + COLS + " FROM tbl_Mobile WHERE price >= ? AND price <= ? ORDER BY price";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setFloat(1, min); ps.setFloat(2, max);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) list.add(map(rs)); }
        }
        return list;
    }

    public Mobile getById(String id) throws Exception {
        String sql = "SELECT " + COLS + " FROM tbl_Mobile WHERE mobileId = ?";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return map(rs); }
        }
        return null;
    }

    public boolean insert(Mobile m) throws Exception {
        String sql = "INSERT INTO tbl_Mobile(" + COLS + ") VALUES(?,?,?,?,?,?,?)";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, m.getMobileId()); ps.setString(2, m.getDescription()); ps.setFloat(3, m.getPrice());
            ps.setString(4, m.getMobileName()); ps.setInt(5, m.getYearOfProduction());
            ps.setInt(6, m.getQuantity()); ps.setBoolean(7, m.isNotSale());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(String id, float price, String description, int quantity, boolean notSale) throws Exception {
        String sql = "UPDATE tbl_Mobile SET price=?, description=?, quantity=?, notSale=? WHERE mobileId=?";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setFloat(1, price); ps.setString(2, description); ps.setInt(3, quantity);
            ps.setBoolean(4, notSale); ps.setString(5, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String id) throws Exception {
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM tbl_Mobile WHERE mobileId = ?")) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
