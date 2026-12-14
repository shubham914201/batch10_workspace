package com.rc.statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class UpdateName {
	     public static void main(String[] args) throws Exception{
	    	 Connection con=null;
	     	Statement stmt=null;
	     	
	     	try {
	     		Class.forName("com.mysql.cj.jdbc.Driver");
	     		
	     		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/b10_database","root","root");
	     		
	     		stmt=con.createStatement();
	     		
	     		String query="update student_details set name= 'abhi' where id=103";
	     		
	     		int rs=stmt.executeUpdate(query);
	     		
	     		System.out.println(rs+" rows effected");
	     		System.out.println("update stmt executed");
	     		
	     	}catch(Exception e) {
	     		e.printStackTrace();
	     	}finally {
	     		try {
	     			con.close();
	     			stmt.close();
	     		}catch(Exception e2) {
	     			e2.printStackTrace();
	     		}
	     	}
		}
	}
