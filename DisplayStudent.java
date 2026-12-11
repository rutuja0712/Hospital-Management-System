package practice;
import java.sql.*;


public class DisplayStudent {
	public static void main(String[] args) {
	
	String url = "jdbc:mysql://localhost:3306/jdbc_demo";
	String username = "root";
	String password = "It@123";
	
	try {
		// Step 1: Establish connection 
		Connection con = DriverManager.getConnection( 
		url, username, password);

		// Step 2: Create statement

		Statement stmt = con.createStatement(); 
		
		// Step 3: Execute SELECT query 
		ResultSet rs = stmt.executeQuery( 
				"SELECT * FROM student where marks>80" 
				);
		
		// Step  4: display records
		while (rs.next()) {
			int id = rs.getInt("id");
			String name = rs.getString("name");
			int marks = rs.getInt("marks");
			
			System.out.println(
					id + " " + name + " "+ marks 
					);

			}

			// Step 5: Close resources

			rs.close();
			stmt.close();
			con.close();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

}
