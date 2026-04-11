package com.homepractising;

import java.util.Scanner;

public class BinaryBitsReplaces {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		 String s=Integer.toBinaryString(a);
		 s=s.replaceAll("1","2");
		 s=s.replaceAll("0","1");
		 s=s.replaceAll("2","0");
         System.out.println(s);
         int b=Integer.parseInt(s,2);
         System.out.println(b);
	}

}
