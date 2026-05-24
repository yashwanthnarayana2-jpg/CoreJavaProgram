package com.alltasks;

import com.homepractising.CustomizeException;
import java.util.Scanner;

public class Taska47CustException {

	public static void main(String[] args) throws CustomizeException {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age ");
		int age = sc.nextInt();
		try {
			if (age >= 18) {
				System.out.println("You are Eligibility Certeria!!");
			} else {
				throw new CustomizeException("You are Eligibility Certeria!");
			}
		} catch (CustomizeException e) {
			System.err.println(e.getMessage());
		}
		finally {
			sc.close();
		}
	}

}
