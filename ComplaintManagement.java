
import java.sql.*;
import java.util.Scanner;

public class ComplaintManagement {

    static Scanner sc = new Scanner(System.in);

    static class User {
        int userId;
        String name;
        String role;
    }

    // LOGIN
    public static User login() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return null;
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
                User user = new User();
                user.userId = rs.getInt("user_id");
                user.name = rs.getString("name");
                user.role = rs.getString("role");

                rs.close();
                ps.close();
                con.close();

                return user;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Invalid Email or Password!");
        return null;
    }

    // ADD COMPLAINT
    public static void addComplaint(int loggedInUserId,
                                    boolean adminMode) {

        try {
            Connection con = DBConnection.getConnection();

            int userId = loggedInUserId;

            if (adminMode) {
                System.out.print("Enter Student User ID: ");
                userId = Integer.parseInt(sc.nextLine());
            }

            System.out.print("Enter Category ID: ");
            int categoryId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Title: ");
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

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Complaint Added Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW COMPLAINTS
    public static void viewComplaints(int userId, boolean ownOnly) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM complaints";

            if (ownOnly) {
                sql += " WHERE user_id = ?";
            }

            sql += " ORDER BY complaint_id DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            if (ownOnly) {
                ps.setInt(1, userId);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("\nComplaint ID: " +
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

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE COMPLAINT STATUS
    public static void updateComplaint() {

        try {
            System.out.print("Enter Complaint ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.println("1. Pending");
            System.out.println("2. In Progress");
            System.out.println("3. Resolved");

            System.out.print("Select New Status: ");
            int choice = Integer.parseInt(sc.nextLine());

            String status;

            switch (choice) {
                case 1:
                    status = "Pending";
                    break;
                case 2:
                    status = "In Progress";
                    break;
                case 3:
                    status = "Resolved";
                    break;
                default:
                    System.out.println("Invalid Status!");
                    return;
            }

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE complaints SET status = ? " +
                         "WHERE complaint_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Complaint Updated Successfully!");
            else
                System.out.println("Complaint ID Not Found!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE COMPLAINT
    public static void deleteComplaint() {

        try {
            System.out.print("Enter Complaint ID: ");
            int id = Integer.parseInt(sc.nextLine());

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM complaints " +
                         "WHERE complaint_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Complaint Deleted Successfully!");
            else
                System.out.println("Complaint ID Not Found!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // STUDENT REGISTRATION
    public static void registerStudent() {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database Connection Failed!");
                return;
            }

            System.out.println("\n===== STUDENT REGISTRATION =====");

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (name.isEmpty() || email.isEmpty() ||
                password.isEmpty()) {
                System.out.println("All fields are required!");
                con.close();
                return;
            }

            String sql = "INSERT INTO users " +
                "(name, email, password, role) " +
                "VALUES (?, ?, ?, 'student')";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Registration Successful!");
                System.out.println("You can now Login.");
            }

            ps.close();
            con.close();

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {
            System.out.println("Email already registered!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    // STUDENT MENU
    public static void studentMenu(User user) {

        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Add Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addComplaint(user.userId, false);
                    break;
                case 2:
                    viewComplaints(user.userId, true);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // STAFF MENU
    public static void staffMenu() {

        while (true) {
            System.out.println("\n===== STAFF MENU =====");
            System.out.println("1. View All Complaints");
            System.out.println("2. Update Complaint Status");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    viewComplaints(0, false);
                    break;
                case 2:
                    updateComplaint();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ADMIN MENU
    public static void adminMenu() {

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Complaint");
            System.out.println("2. View All Complaints");
            System.out.println("3. Update Complaint");
            System.out.println("4. Delete Complaint");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addComplaint(0, true);
                    break;
                case 2:
                    viewComplaints(0, false);
                    break;
                case 3:
                    updateComplaint();
                    break;
                case 4:
                    deleteComplaint();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== COMPLAINT MANAGEMENT SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Student Registration");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    User user = login();

                    if (user != null) {

                        System.out.println("\nWelcome " + user.name);
                        System.out.println("Role: " + user.role);

                        if (user.role.equalsIgnoreCase("admin")) {
                            adminMenu();
                        }
                        else if (user.role.equalsIgnoreCase("staff")) {
                            staffMenu();
                        }
                        else if (user.role.equalsIgnoreCase("student")) {
                            studentMenu(user);
                        }
                        else {
                            System.out.println("Invalid User Role!");
                        }
                    }
                    break;

                case 2:
                    registerStudent();
                    break;

                case 3:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}