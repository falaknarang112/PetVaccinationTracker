package petVaccination2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection()
            throws SQLException {

        String url =
            "jdbc:mysql://localhost:3306/pet_tracker";

        String username = "root";
        String password = "NewPassword123";

        return DriverManager.getConnection(
            url, username, password
        );
    }
}
