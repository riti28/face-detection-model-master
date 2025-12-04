import java.sql.*;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:33060/criminals";
        String user = "root";
        String password = "6969";

        try {
            

            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to MySQL!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM criminal_dataset_fixed"); // replace with your table

            while(rs.next()) {
                System.out.println(rs.getInt("ID") + " " + rs.getString("Name"));
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            
            
        }
    }

}
