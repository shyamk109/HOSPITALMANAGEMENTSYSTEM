
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Doctor {
    private Connection connection;

    public Doctor(Connection connection) {
        this.connection = connection;
    }

    
    public void viewdoctors() {
        String query = "SELECT * FROM doctors";
        try (PreparedStatement preparedstmt = connection.prepareStatement(query);
             ResultSet result = preparedstmt.executeQuery()) {

            System.out.println("ID | NAME | SPECIALIZATION");
            System.out.println("--------------------------------");

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                String specialization = result.getString("specialization"); // ✅ Fixed spelling

                
                System.out.println(id + " | " + name + " | " + specialization);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public boolean getDoctorId(int id) {
        String query = "SELECT * FROM doctors WHERE id = ?";
        try (PreparedStatement preparedstmt = connection.prepareStatement(query)) {
            preparedstmt.setInt(1, id);
            ResultSet result = preparedstmt.executeQuery();
            return result.next(); // ✅ Direct return
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
