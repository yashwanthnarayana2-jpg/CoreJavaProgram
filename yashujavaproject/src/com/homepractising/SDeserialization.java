package com.homepractising;

import java.io.File;
import java.io.FileInputStream;
//import java.io.FileNotFoundException;
import java.io.ObjectInputStream;

public class SDeserialization {

	public static void main(String[] args) throws Exception {
		File f = new File("C:\\FileException\\yashu.ser");
		FileInputStream fis = new FileInputStream(f);
		ObjectInputStream ois = new ObjectInputStream(fis);
		User u = (User) ois.readObject();
		System.out.println(u.uName);
		System.out.println(u.uId);
		System.out.println(u.upassword);
		ois.close();
	}

}
