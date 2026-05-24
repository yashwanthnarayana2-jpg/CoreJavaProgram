package com.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Myjdbc1 {
  Connection con=null;
	public void insertData(int sid,String sname,int marks ) throws Exception {
		try {
			con= DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?)");
		     ps.setInt(1,sid);
		     ps.setString(2,sname);
		     ps.setInt(3,marks);
		
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	
	
}
