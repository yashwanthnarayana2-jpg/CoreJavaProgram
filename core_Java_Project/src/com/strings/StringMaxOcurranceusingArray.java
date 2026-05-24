package com.strings;

import java.util.Scanner;

public class StringMaxOcurranceusingArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter string");
		String str =  sc.nextLine();
		 
		int arr[] = new int[127];
		for (int i = 0; i < str.length(); i++) {
			arr[str.charAt(i)] = arr[str.charAt(i)]+1;
		}
		int max = -1;
		char c = ' ';
		for (int i = 0; i < str.length(); i++) {
			if (arr[str.charAt(i)] > max) {
				max = arr[str.charAt(i)];
				c = str.charAt(i);
			}
		}
		  

		System.out.println("max ocurrance value:" + max);
		System.out.println("max ocurrance character:" + c);
	sc.close();}
}
