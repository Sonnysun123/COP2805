import java.sql.*;

public class HW7 {
    public static void main(String[] args) {
        Connection connection;
        try {
            ResultSet results = null;
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","");
            Statement statement = connection.createStatement();
            results = statement.executeQuery("SELECT * FROM Employees");
            while (results.next()) {
                int id = results.getInt("employeeId");
                String firstName = results.getString("firstName");
                String lastName = results.getString("lastName");
                System.out.println(id + " " + firstName + " " + lastName);
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
