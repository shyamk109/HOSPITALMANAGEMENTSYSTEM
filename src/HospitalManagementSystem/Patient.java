
import java.util.*;
import java.sql.*;

public class Patient {
    private Connection connection;
    private Scanner sc;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.sc = scanner;
    }

    public void addpatient() {
        System.out.print("Enter patient name: ");
        String name = sc.next();
        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Patient Gender: ");
        String gender = sc.next();

        try {
            
            String query = "INSERT INTO PATIENTS(ID, ENAME, AGE, GENDER) VALUES (PATIENT_SEQ.NEXTVAL, ?, ?, ?)";
            
            PreparedStatement preparedstmt = connection.prepareStatement(query);
            preparedstmt.setString(1, name);
            preparedstmt.setInt(2, age);
            preparedstmt.setString(3, gender);

            int affectedrows = preparedstmt.executeUpdate();
            if (affectedrows > 0) {
                System.out.println("Patient added successfully");
            } else {
                System.out.println("Failed to add patient");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewpatients() {
        String query = "SELECT * FROM PATIENTS";
        try {
            PreparedStatement preparedstmt = connection.prepareStatement(query);
            ResultSet result = preparedstmt.executeQuery();

            System.out.println("ID | ENAME | AGE | GENDER");
            while (result.next()) {
                int id = result.getInt("ID");         
                String name = result.getString("ENAME"); 
                int age = result.getInt("AGE");
                String gender = result.getString("GENDER");

                System.out.println(id + " | " + name + " | " + age + " | " + gender);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientId(int id) {
        String query = "SELECT * FROM PATIENTS WHERE ID=?"; 
        try {
            PreparedStatement preparedstmt = connection.prepareStatement(query);
            preparedstmt.setInt(1, id);
            ResultSet result = preparedstmt.executeQuery();
            return result.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
