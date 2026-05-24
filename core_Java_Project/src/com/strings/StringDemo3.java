package com.strings;
//split,trim
public class StringDemo3 {

	public static void main(String[] args) {
		char ch[] = { '1', '4', '3' };
		System.out.println(ch);
		String s = "java";
		String str = "madam";
		String rev = "";
		//getBytes
		byte[] c = s.getBytes();
		for (int i = c.length - 1; i >= 0; i--) {
			System.out.print((char) c[i]);
		}
		System.out.println();
		//toCharArray
		char s1[] = s.toCharArray();
		System.out.println(s1);
		for (int i = s1.length - 1; i >= 0; i--) {
			System.out.print(s1[i]);
		}
		System.out.println();
		//charAt()
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}
		System.out.println(rev);
        //trim()
		String str1="           Java is simple             ";
		System.out.println(str1.trim());
		//split()
		String str2="java  is   Simple at vcube";
		String words[]=str2.split("\\s");
		for(String word:words) {
			System.out.print(word);
		}
		System.out.println();
		System.out.println("******************");
		String words1[]=str2.split("\\s+");
		for(String word:words1) {
			System.out.println(word);
		}
		
	}

}
