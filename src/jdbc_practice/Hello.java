import java.sql.*;

public class Hello{
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        String url = "jdbc:mysql://localhost:3306/hotel_db" ;
        String username = "root";
        String password = "3402ajay";
        String query = "select * from reservations";

        try {
             
            System.out.println("try to connect");

            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection con = DriverManager.getConnection(url,username,password);

            System.out.println("connection established");
              
            PreparedStatement pstmt = con.prepareStatement(query);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("reservation_id");
                String name = rs.getString("guest_name");
                int room = rs.getInt("room_number");
                String contact = rs.getString("contact_number");
                Timestamp date = rs.getTimestamp("reservation_date");

            System.out.println("ID: " + id + " | Name: " + name + " | Room: " + room + " | Contact: " + contact + " | Date: " + date);
            }




        } catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
      






        
    }
}