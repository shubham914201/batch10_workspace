package com.rc.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args) throws SQLException {
		Connection con = null;
		Statement stmt = null;

		try {

			// load and register the driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// estab the connection
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/b10_database", "root", "root");

			// create stmt
			stmt = con.createStatement();

//         String qry="create table student_details (id int primary key, name varchar(20), marks decimal(5,3))";

			String qry = "insert into student_details(id, name, marks) values(103, 'ravi', 75.0)";
			// execute and process the result

			int rs = stmt.executeUpdate(qry);
			if (rs > 0) {
				System.out.println(rs + "rows inserted");
			} else {
				System.out.println("no rows inserted");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			con.close();
			stmt.close();
		}
	}
}
