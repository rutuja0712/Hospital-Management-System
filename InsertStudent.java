package practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.SQLException;

public class InsertStudent {
	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/jdbc_demo";
		String username = "root";
		String password = "It@123";
		
		try {
			// Step 1: Establish connection 
			Connection con = DriverManager.getConnection(
					 url, username, password
					 );

			// Step 2: Create SQL query
			String query = "INSERT INTO student VALUES (?, ?, ?)";
			
			Scanner sc = new Scanner(System.in);
			System.out.println("enter rollno");
			int n1 = sc.nextInt();
			sc.nextLine();
			System.out.println("enter name");
			String n2= sc.nextLine();
			System.out.println("enter marks");
			int n3 = sc.nextInt();
			
			//String query = "INSERT INTO student VALUES (1, 'Rahul', 85)";
			//String query1 = "INSERT INTO student VALUES (2, 'priya', 75)";
			//String query2 = "INSERT INTO student VALUES " +
		      //         "(3, 'Priya', 75), " +
		        //       "(4, 'Rutuja', 90), " +
		          //     "(5, 'Ruchita', 80)";

			// Step 3: Create Statement

			PreparedStatement ps = con.prepareStatement(query);
			
			//Step 4 : Execute query
			
			ps.setInt(1,n1);
			ps.setString(2,n2);
			ps.setInt(3,n3);
			
			int rows = ps.executeUpdate();
			//int rows = stmt.executeUpdate(query);
			//int rows1 = stmt.executeUpdate(query1);
			//int rows2 = stmt.executeUpdate(query2);
			
			System.out.println(rows+ "record inserted succesfully");
			
			//step 5: close resources
			
			ps.close();
			con.close();
			//stmt.close();
			//con.close();
			
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
		