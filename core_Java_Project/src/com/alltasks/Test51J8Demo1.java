package com.alltasks;
//Write a java program to Reverse a String Using Lambda
@FunctionalInterface
interface Reversed {
	public void reverse(String s);
}

public class Test51J8Demo1 {

	public static void main(String[] args) {

		Reversed r = (s) -> {
			String rev = "";
			for (int i = s.length() - 1; i >= 0; i--) {
				rev = rev + s.charAt(i);
			}
			System.out.println(rev);

		};
		r.reverse("java");
		System.out.println();
	}

}
