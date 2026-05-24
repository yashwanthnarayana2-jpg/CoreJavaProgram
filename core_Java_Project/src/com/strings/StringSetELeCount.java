package com.strings;

import java.util.Scanner;

public class StringSetELeCount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 3;
		int max = 0;
		int count = 0;
		String str = "bbbaaabab";
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == 'a') {
				count++;
				if (count > max) {
					max = count;
				}}
				else {
					count=0;
				}

			

		}

		System.out.println(max);
	}

}
