package com.homepractising;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;

public class FileBufferReadWrite {

	public static void main(String[] args) throws IOException {
		System.out.println("main started");
		FileWriter f1 = new FileWriter("C:\\FileException\\Roy\\Yash.txt");
		BufferedWriter bw=new BufferedWriter(f1);
		bw.write("hello guys good morning!!..........");
		bw.newLine();
		bw.write("yashwanth_Roy .....");
		bw.close();
		FileReader fr=new FileReader("C:\\FileException\\Roy\\Yash.txt");
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine();
		while(line != null) {
			System.out.println(line);
			line=br.readLine();
		}
		br.close();
		System.out.println("main ended");
	}

}
