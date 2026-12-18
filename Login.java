
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return;
            }

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String sql = "SELECT user_id, name, role FROM users " +
                         "WHERE email = ? AND password = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nLogin Successful!");

                System.out.println("User ID: " +
                    rs.getInt("user_id"));

                System.out.println("Welcome, " +
                    rs.getString("name"));

                String role = rs.getString("role");

                System.out.println("Role: " + role);

                if (role.equalsIgnoreCase("admin")) {
                    System.out.println("Admin Login!");
                }
                else if (role.equalsIgnoreCase("staff")) {
                    System.out.println("Staff Login!");
                }
                else if (role.equalsIgnoreCase("student")) {
                    System.out.println("Student Login!");
                }

            } else {
                System.out.println("Invalid Email or Password!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
