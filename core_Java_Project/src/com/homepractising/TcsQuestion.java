package com.homepractising;

import java.util.Scanner;

public class TcsQuestion {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 int a=sc.nextInt();
		 if(a<0) {
			  System.out.println("error");;
		 }
		 else if(a<=1000) {
			  System.out.println(a-(a*5/100));
		 }
		 else if(a>1000||a<5000) {
			  System.out.println(a-(a*10/100));
		 }
		 else{
			  System.out.println(a-(a*15/100));
		 }
	sc.close();}

}
