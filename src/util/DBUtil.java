package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/contactdb",
                "root",
                "Radhe0108"
            );

            return conn;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}