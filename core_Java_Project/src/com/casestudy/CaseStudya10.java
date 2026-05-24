package com.casestudy;

import java.util.Scanner;
import com.homepractising.CustomizeException;

public class CaseStudya10 {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("welcome to ATM");
			double bal = 1000;
			System.out.println("Enter Withdrawal Amount");
			double w = sc.nextDouble();

			if (w <= bal) {
				System.out.println("Successfully withdrawal amount");
				System.out.println("current bal=" + (bal - w));
				System.out.println("transaction completed");
			} else {
				throw new CustomizeException("//:InSufficient Funds://");
			}
		} catch (CustomizeException e) {
			e.printStackTrace();
		}
finally {
	sc.close();}
	}
}
