package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection con;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                // user rahul / password 12345
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/quiz_app?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "rahul",
                    "12345"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
