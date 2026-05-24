package com.alltasks;
import java.util.Scanner;
import com.homepractising.CustomizeException;
public class Taska47CustException1 {

	public static void main(String[] args) throws CustomizeException {
		 Scanner sc=new Scanner(System.in);
		 String user="^[A-Za-z]{5,20}$";
         String valid="^[A-Z][a-z0-9]{4,6}$";
	  		try {
			System.out.println("Enter your name");
			String s=sc.next();
			if(s.matches(user)) {
				System.out.println("User name correct ");
			}
			else {
				throw new CustomizeException("invalid username ");
			}
			System.out.println("enter number");
			int n=sc.nextInt();
			if(n>=0){
				System.out.println("positive number ");
			}else {
			throw new CustomizeException("Negative Number");}
			System.out.println("enter password ");
			String p=sc.next();
			 if(p.matches(valid)) {
				 System.out.println("correct password");
			 }
			 else {
			throw new CustomizeException("invalid password");}
		}catch (CustomizeException e) {
			System.out.println(e.getMessage());
		}
		
		finally {
			sc.close();
		}
		
	}

}
