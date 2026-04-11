package com.casestudy;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

//serialization and deserialization
class StudentData {
	int sId;
	String sName;
	int sMarks;

	StudentData(int sId, String sName, int sMarks) {
		this.sId = sId;
		this.sName = sName;
		this.sMarks = sMarks;
	}
}

public class CaseStudya11 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException, IOException {
		System.out.println("Main Started");
		// objection
		StudentData sd = new StudentData(101, "yash", 100);
		// jdbc
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/yashu", "root", "root");
		Statement st = con.createStatement();
		// create table
		String create = "create table if not exists StudentData(" + "sId int primary key,"
				+ "sName varchar(30) not null," + "sMarks int not null)";
		st.executeUpdate(create);
		System.out.println("created table");
		// insert values
		String insert = "insert into StudentData(?, ?, ?)";
		PreparedStatement ps = con.prepareStatement(insert);
		ps.setInt(1,sd.sId);
		ps.setString(2, sd.sName);
		ps.setInt(3, sd.sMarks);
		System.out.println("insert sucessfully");
		FileOutputStream fos = new FileOutputStream("C:\\FileException\\yashu.db");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(sd);
		oos.close();
	}
}
