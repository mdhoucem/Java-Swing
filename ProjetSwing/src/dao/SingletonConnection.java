package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/cv";
    private static final String USER = "root";
    private static final String PASSWORD = "md1988houcem";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // S'assurer que le driver est chargé
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getInstance() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
