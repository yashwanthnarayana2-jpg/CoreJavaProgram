package com.casestudy;

import java.util.Scanner;

public class CaseStudya12 {
	
public boolean validatePw(String password){
	if(password.matches("^[0-9 a-z A-Z + @!#$%&*]{1,8}$")) {
		if(password.length()==8) {
		  return true; 
	 }}
	else {
		return false;
	}
	return false;
	
}
	public static void main(String[] args) {
		CaseStudya12 cs=new CaseStudya12();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Password");
		 String password=sc.nextLine();
		  if(cs.validatePw(password)) {
			  System.out.println("Strong password");
		  }
		  else {
			  System.err.println("weak password  no lessthan 8 characters"
			  		+ "uppercase  spl characters numbers");
		  }
		 
	sc.close();}
}
