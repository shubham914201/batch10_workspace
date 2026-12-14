package com.rc.statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteData {
	   public static void main(String[] args) throws Exception{
	    	 Connection con=null;
	     	Statement stmt=null;
	     	
	     	try {
	     		Class.forName("com.mysql.cj.jdbc.Driver");
	     		
	     		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/b10_database","root","root");
	     		
	     		stmt=con.createStatement();
	     		
	     		String query="delete from student_details where id=103";
	     		
	     		int rs=stmt.executeUpdate(query);
	     		
	     		if(rs>1) {
	     		System.out.println(rs+" rows deleted");
	     		}else {
	     		System.out.println("no rows deleted");	
	     		}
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
