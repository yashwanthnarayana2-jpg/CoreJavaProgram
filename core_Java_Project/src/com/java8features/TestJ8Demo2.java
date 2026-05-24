package com.java8features;

import java.util.Scanner;

interface din1{
	public abstract boolean validate(int a);
}
  
public class TestJ8Demo2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int p=sc.nextInt();
	 din1 d=(n)-> {
		if(n==1 || n==0) {return false;};
		if(n==2) {return true;};
		for(int i=3;i<n;i++) {
		  if(n%3==0) return false;
		}
		return true; };
	 if(d.validate(p)) {
		 System.out.println("prime");
	 }
	 else {
		 System.out.println("not prime");
	 }

	sc.close();}

}
