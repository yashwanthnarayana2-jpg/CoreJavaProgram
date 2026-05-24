package com.jdbc;
//import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
 
public class Myjdbc {

	public static void main(String[] args) {
		
	Connection con=null;
	PreparedStatement p = null,p1=null;
	ResultSet rs=null;
		try {
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 con= DriverManager.getConnection("jdbc:mysql://localhost:3306/practicing",
				 "root","root");
		 //PreparedStatement p=con.prepareStatement("create t
		   p=con.prepareStatement("create table if not exists java (course varchar(30) not null,fees int not null );");
		 p.execute(); 
		 System.out.println("table java created");
		  p1=con.prepareStatement("insert into java values(?,?)");
		 p1.setString(1,"devops");
		 p1.setInt(2, 36000);
		 p1.executeUpdate();
	     rs=p1.executeQuery("select * from java");
		 while(rs.next()) {
			 System.out.println(rs.getString(1)+" "+rs.getInt(2));
		 }
	     }
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
            try {
                if (rs != null) rs.close();
                if (p != null) p.close();
                if (p1 != null) p1.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
	}
}}
