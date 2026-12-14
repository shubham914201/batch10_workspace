package com.rc.statement;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class FetchData {
    public static void main(String[] args) throws Exception{
		
    	Connection con=null;
    	Statement stmt=null;
    	ResultSet rs=null;
    	
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		
    		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/b10_database","root","root");
    		
    		stmt=con.createStatement();
    		
    		String query="Select * from student_details";
    		
    		rs=stmt.executeQuery(query);
    		
    		while(rs.next()) {
    			int id=rs.getInt("id");
    			String name=rs.getString("name");
    			Double marks=rs.getDouble("marks");
    			
    			System.out.println("id: "+id+" name: "+name+" marks: "+marks);
    		}
    		
    	}catch(Exception e1) {
    		e1.printStackTrace();
    	}finally {
    		try {
    		con.close();
    		stmt.close();
    		rs.close();
    	  }catch(Exception e2) {
    		e2.printStackTrace();
    	  }
	}
    }
}
