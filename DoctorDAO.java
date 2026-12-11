package practice;

import java.sql.*;

public class DoctorDAO {

    public void addDoctor(Doctor doctor) {

        String query = "INSERT INTO Doctor(name, specialization, contact, consultation_fee) VALUES(?,?,?,?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getContact());
            ps.setDouble(4, doctor.getConsultationFee());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor added successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void displayDoctorsBySpecialization(String specialization) {

        String query = "SELECT * FROM Doctor WHERE specialization = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, specialization);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No doctors found for this specialization!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}