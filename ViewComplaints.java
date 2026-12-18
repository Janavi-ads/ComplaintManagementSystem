import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class ViewComplaints {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM complaints";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println("Complaint ID: " +
                    rs.getInt("complaint_id"));

                System.out.println("Title: " +
                    rs.getString("title"));

                System.out.println("Description: " +
                    rs.getString("description"));

                System.out.println("Location: " +
                    rs.getString("location"));

                System.out.println("Status: " +
                    rs.getString("status"));

                System.out.println("----------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}