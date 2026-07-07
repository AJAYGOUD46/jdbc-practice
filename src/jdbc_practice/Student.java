import java.sql.*;

public class Student {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/hotel_db";
        String username = "root";
        String password = "3402ajay";

        // Query to select everything from the table
        String query = "SELECT * FROM reservations";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            
            // Create the PreparedStatement for the full selection
            PreparedStatement pstmt = con.prepareStatement(query);

            // Since there are no '?' placeholders, we can execute it immediately!
            ResultSet rs = pstmt.executeQuery();

            System.out.println("--- PRINTING ALL RESERVATIONS ---");
            System.out.printf("%-5s | %-15s | %-11s | %-14s%n", "ID", "Guest Name", "Room Number", "Contact No");
            System.out.println("---------------------------------------------------------");
            
            // Loop through every single row in the table
            while (rs.next()) {
                int id = rs.getInt("reservation_id");
                String name = rs.getString("guest_name");
                int room = rs.getInt("room_number");
                String contact = rs.getString("contact_number");

                System.out.printf("%-5d | %-15s | %-11d | %-14s%n", id, name, room, contact);
            }

            // Close resources
            rs.close();
            pstmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}