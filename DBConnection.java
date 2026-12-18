
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/roshini";
            String username = "root";
           String password = System.getenv("DB_PASSWORD");

            con = DriverManager.getConnection(
                url, username, password
            );

        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }

    public static void main(String[] args) {
        Connection con = getConnection();

        if (con != null) {
            System.out.println("Database Connected Successfully!");
        }
    }
}
