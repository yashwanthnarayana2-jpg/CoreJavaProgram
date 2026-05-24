package com.homepractising;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class User implements Serializable {

	private static final long serialVersionUID = 1L;
	String uName = "Yashwanth";
	int uId = 118;
	transient String upassword = "Royal@143";

}

public class Serialization {

	public static void main(String[] args) throws Exception {
		File f = new File("C:\\FileException\\yashu.ser");
		FileOutputStream fos = new FileOutputStream(f);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		User u = new User();
		oos.writeObject(u);
		oos.close();
	}

}
