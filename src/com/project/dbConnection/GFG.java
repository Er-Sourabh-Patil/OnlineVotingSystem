package com.project.dbConnection;
//Java program to set up connection and get all data from table
import java.sql.*;

public class GFG {
	public static void main(String arg[])
	{
		Connection connection = null;
		try {
			// below two lines are used for connectivity.
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/evoting",
				"root", "root");

			// mydb is database
			// mydbuser is name of database
			// mydbuser is password of database

			Statement statement;
			statement = connection.createStatement();
			ResultSet resultSet;
			resultSet = statement.executeQuery(
				"select * from user");
			System.out.println("ys : ");
			int id;
			String fname;
			while (resultSet.next()) {
				id = resultSet.getInt("id");
				fname = resultSet.getString("fname").trim();
				System.out.println("id : " + id
								+ " fname : " + fname);
			}
			resultSet.close();
			statement.close();
			connection.close();
		}
		catch (Exception exception) {
			System.out.println(exception);
		}
	} // function ends
} // class ends
