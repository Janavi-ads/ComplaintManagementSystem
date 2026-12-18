
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddComplaint {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter User ID: ");
            int userId = sc.nextInt();

            System.out.print("Enter Category ID: ");
            int categoryId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Complaint Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Description: ");
            String description = sc.nextLine();

            System.out.print("Enter Location: ");
            String location = sc.nextLine();

            String sql = "INSERT INTO complaints " +
                "(user_id, category_id, title, description, location) " +
                "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, categoryId);
            ps.setString(3, title);
            ps.setString(4, description);
            ps.setString(5, location);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Complaint Added Successfully!");
            }

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
