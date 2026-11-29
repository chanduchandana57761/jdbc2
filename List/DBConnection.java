
package List;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String user = "root";
        String password = "Admin@123";

        return DriverManager.getConnection(url, user, password);
    }
}
