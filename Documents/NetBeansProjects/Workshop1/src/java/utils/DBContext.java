package utils;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    // Change server / user / password to match your SQL Server
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=Workshop1;encrypt=true;trustServerCertificate=true";
    private static final String USER = "SA";
    private static final String PASS = "12345";

    public static Connection getConnection() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
