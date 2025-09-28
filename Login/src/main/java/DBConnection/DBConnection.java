package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection {
    private static final String DB_URL = "jdbc:sqlserver://LAPTOP-J331KMC1:1433;databaseName=ltweb;integratedSecurity=true;";
    private static Connection con;

    public static Connection getConnection() throws ClassNotFoundException {
        con = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            con = DriverManager.getConnection(DB_URL);
        } catch (SQLException e) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, null, e);
        }
        return con;
    }

    public static void main(String[] args) {
        try {
            Connection c = getConnection();
            if (c == null) {
                System.out.println("Something wrong");
            } else {
                System.out.println("OK - Connected to SQL Server");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
