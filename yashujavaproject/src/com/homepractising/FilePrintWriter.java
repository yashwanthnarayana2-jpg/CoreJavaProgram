package com.homepractising;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class FilePrintWriter {

	public static void main(String[] args) throws Exception {
		System.out.println("main method started!!");
		FilePrintWriter f=new FilePrintWriter();
		FilePrintWriter f1=new FilePrintWriter();
		//file
		FileWriter fw = new FileWriter("C:\\FileException\\Roy\\Yash1.txt");
		PrintWriter pw = new PrintWriter(fw);
		pw.println(143);
		pw.println("Classic Dancer");
		pw.println('b');
		pw.println(12.00f);
		pw.println(f);
		pw.println(f==f1);
		//adding additional data,remove old data  by using path,true
		//FileWriter fw = new FileWriter("C:\\FileException\\Roy\\Yash1.txt",true);
		pw.println(" welcome to hyderabad");
		pw.close();
		//file read
		FileReader fr=new FileReader("C:\\FileException\\Roy\\Yash1.txt");
		BufferedReader br=new BufferedReader(fr);
		String r=br.readLine();
		while(r!=null) {
			System.out.println(r);
			r=br.readLine();
		}
		br.close();
		
	}

}
