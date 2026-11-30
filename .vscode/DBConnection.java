package .vscode;

import java.sql.*;

public class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db",
            "root", "Admin@123");
    }
}