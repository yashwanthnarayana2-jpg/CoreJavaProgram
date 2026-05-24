package com.alltasks;

import java.util.Scanner;
import java.util.function.Predicate;

public class Taska51J8Predicate {

	public static void main(String[] args) {
		boolean b;
		Scanner sc = new Scanner(System.in);
		do {
			System.out.println("enter number");
			int n = sc.nextInt();
			Predicate<Integer> p1 = (i) -> i % 4 == 0;
			Predicate<Integer> p2 = (i) -> i % 100 == 0;
			Predicate<Integer> p3 = (i) -> i % 400 == 0;
			if ((p1.and((p2).negate())).or(p3).test(n)) {
                 b=true;
				System.out.println("leap");
				 return;
			} else {
				System.out.println("not leap");
			}
			System.out.println("Do you want to continue? true/false");
            b = sc.nextBoolean();
		} while (b);
	 }

}
