package practice;
import java.sql.*;


public class PatientDAO {

    public void addPatient(Patient patient) {

        String query = "INSERT INTO Patient(name, age, gender, contact, disease) VALUES(?,?,?,?,?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getGender());
            ps.setString(4, patient.getContact());
            ps.setString(5, patient.getDisease());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient added successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
        public void displayPatients() {

            String query = "SELECT * FROM Patient";

            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(query);

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    System.out.println("Patient ID: " + rs.getInt("patient_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Gender: " + rs.getString("gender"));
                    System.out.println("Contact: " + rs.getString("contact"));
                    System.out.println("Disease: " + rs.getString("disease"));

                    System.out.println("--------------------------");
                }

                rs.close();
                ps.close();
                con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        public void searchPatient(int patientId) {

            String query = "SELECT * FROM Patient WHERE patient_id = ?";

            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, patientId);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    System.out.println("Patient Found!");

                    System.out.println("ID: " + rs.getInt("patient_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Gender: " + rs.getString("gender"));
                    System.out.println("Contact: " + rs.getString("contact"));
                    System.out.println("Disease: " + rs.getString("disease"));

                } else {
                    System.out.println("Patient not found!");
                }

                rs.close();
                ps.close();
                con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        public void displayOlderPatients() {

            String query = "SELECT * FROM Patient WHERE age > 50";

            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(query);

                ResultSet rs = ps.executeQuery();

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Patient ID: " + rs.getInt("patient_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Disease: " + rs.getString("disease"));

                    System.out.println("----------------------");
                }

                if (!found) {
                    System.out.println("No patients above age 50!");
                }

                rs.close();
                ps.close();
                con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        public void updateContact(int patientId, String newContact) {

            String query = "UPDATE Patient SET contact = ? WHERE patient_id = ?";

            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, newContact);
                ps.setInt(2, patientId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Contact updated successfully!");
                } else {
                    System.out.println("Patient not found!");
                }

                ps.close();
                con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        public void deletePatient(int patientId) {

            String query = "DELETE FROM Patient WHERE patient_id = ?";

            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, patientId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Patient deleted successfully!");
                } else {
                    System.out.println("Patient not found!");
                }

                ps.close();
                con.close();

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
        public void countPatients() {

            String query = "SELECT COUNT(*) FROM Patient";

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()
            ) {
                if (rs.next()) {
                    System.out.println("Total Patients: " + rs.getInt(1));
                }

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }