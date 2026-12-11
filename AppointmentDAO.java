package practice;
import java.sql.*;
public class AppointmentDAO {
	public void displayPatientDoctorNames() {

	    String query = "SELECT Patient.name AS PatientName, Doctor.name AS DoctorName " +
	                   "FROM Appointment " +
	                   "JOIN Patient ON Appointment.patient_id = Patient.patient_id " +
	                   "JOIN Doctor ON Appointment.doctor_id = Doctor.doctor_id";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery()
	    ) {
	        boolean found = false;

	        while (rs.next()) {
	            found = true;

	            System.out.println("Patient Name: " + rs.getString("PatientName"));
	            System.out.println("Doctor Name: " + rs.getString("DoctorName"));
	            System.out.println("----------------------");
	        }

	        if (!found) {
	            System.out.println("No appointment records found.");
	        }

	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }
	}
	public void countAppointmentsByDoctor() {

	    String query = "SELECT Doctor.doctor_id, Doctor.name, " +
	                   "COUNT(Appointment.appointment_id) AS total_appointments " +
	                   "FROM Doctor " +
	                   "LEFT JOIN Appointment " +
	                   "ON Doctor.doctor_id = Appointment.doctor_id " +
	                   "GROUP BY Doctor.doctor_id, Doctor.name";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery()
	    ) {
	        while (rs.next()) {
	            System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
	            System.out.println("Doctor Name: " + rs.getString("name"));
	            System.out.println("Total Appointments: " +
	                               rs.getInt("total_appointments"));
	            System.out.println("----------------------");
	        }

	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }
	}
	public void bookAppointment(Appointment appointment) {

	    String query = "INSERT INTO Appointment (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement ps = con.prepareStatement(query)
	    ) {
	        ps.setInt(1, appointment.getPatientId());
	        ps.setInt(2, appointment.getDoctorId());
	        ps.setDate(3, java.sql.Date.valueOf(appointment.getAppointmentDate()));

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Appointment booked successfully!");
	        }

	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	    }
	}
}