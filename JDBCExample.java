package practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCExample {
	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/jdbc_demo";
		String user = "root";
		String password = "It@123";

		try {
			Connection con =
					DriverManager.getConnection(url, user, password);

					System.out.println("Connected to MySQL successfully!");

					con.close();

					} catch (SQLException e) {
					System.out.println("Connection failed!");
					e.printStackTrace();
					}

				}
			}
