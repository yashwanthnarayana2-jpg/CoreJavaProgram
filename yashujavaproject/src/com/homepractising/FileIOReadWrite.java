package com.homepractising;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class FileIOReadWrite {

	public static void main(String[] args) throws Exception{
		System.out.println("main started");
		File f1 = new File("C:\\FileException\\YR1.txt");
		f1.createNewFile();
		FileWriter fw = new FileWriter(f1);
		fw.write("Java is Simple !!");
		fw.write('\n');
		fw.write("ft.Yashwanth");
		fw.close();
		FileReader fr = new FileReader("C:\\FileException\\YR1.txt");
		int a ;
		while ((a = fr.read())!= -1) {
			System.out.print((char) a+" ");
		}
	fr.close();
	 }

}
