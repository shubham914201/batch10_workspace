package com.rc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        
  /*  	java.sql.Driver driver= new com.mysql.cj.jdbc.Driver();
    	DriverManager.registerDriver(driver);
    	
    	System.out.println("Driver registered....");   */
    	
    	try {
    		// 1.load and register the driver
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	
    	   // 2. establiosh connection
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/backendpgm","root","root");
        
           // 3. create statement
        
        Statement stm= con.createStatement();
        
          // 4. wrte sql query
    /*    String qry="create table company( regno int,"
        		                      + " cname varchar(20),"
        		                      + " service varchar(20) )";
        		                      
        		   */
//        String qry="Insert into company(regno, cname, service) values(2141011197, 'techsquare', 'website design')";
         
//          String qry="update company set service='android development' where regno= 2141011197";
          
//          String qry="Insert into company(regno, cname, service) values(2141011198, 'ZeroToInfinity', 'mobile development')";
        
//          String qry="Insert into company(regno, cname, service) values(2141011199, 'PhaseOnePointZero', 'Cloud Support')";
          
//        String qry="Delete from company where regno=2141011199";
          
//          String qry="Drop table emp1";
        
          String qry="select * from company";
        // 5. execute query
        
//        int res = stm.executeUpdate(qry);
        
        // 6. resultset to convert from sql to java codes
          
          ResultSet rs=stm.executeQuery(qry);
        System.out.println(rs);
//        System.out.println("table created....");
          System.out.println("resultset executed");
        while(rs.next()) {
        	System.out.print(rs.getInt(1)+" ");
        	System.out.print(rs.getString(2)+" ");
        	System.out.println(rs.getString(3));
        }
        
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    }
}
