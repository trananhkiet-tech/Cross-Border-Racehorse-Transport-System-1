package dao;
import dto.User;
import java.sql.*;
import utils.DBContext;

public class UserDAO {
    public User getById(String userId) throws Exception {
        String sql = "SELECT userId, password, fullName, role FROM tbl_User WHERE userId = ?";
        try (Connection c = DBContext.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new User(rs.getString(1), rs.getInt(2), rs.getString(3), rs.getInt(4));
            }
        }
        return null;
    }
}
