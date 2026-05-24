package com.strings;

public class StringDemo1 {

	public static void main(String[] args) {
		String s = "yashwanth";// store SCP
		// if string already exsist in scp it ignore and store heap
		String s2 = new String("java");// store SCP,heap
		String s1="java";
		String str = "";
		String str1 = " ";
		System.out.println(s.length());

		s = s.replace('a', 'A');
		s = s.replace('s', 'S');
		s = s.replace('h', 'H');
		s = s.replaceFirst("y", "Y");
		System.out.println(s);
		System.out.println("\"" + s + "\"");
		System.out.println(s.toLowerCase());
		System.out.println(s.toUpperCase());
		System.out.println(s.startsWith("Y"));
		System.out.println(s.startsWith("h"));
		System.out.println(s.codePointAt(0));// y
		System.out.println(s.codePointBefore(2));// a
		System.out.println(s.indexOf('S'));
		System.out.println(s.indexOf('A', 2));
		System.out.println(s.indexOf("Y"));
		// when empty then its also a blank
		System.out.println(str.isEmpty());// nothing in str
		System.out.println(str.isBlank());
		// when no empty then its also blank
		System.out.println(str1.isEmpty());
		System.out.println(str1.isBlank());
		System.out.println("*****************");
		System.out.println(s1 == s2);
		// heap store data into scp ---->intern
		s2=s2.intern();
		System.out.println(s1 == s2);
		System.out.println("*****************");
		System.out.println(s1.contains(s2));
		System.out.println(s1.compareTo(s2));
		s1=s1.concat(" is simple");
		System.out.println(s1);

	}

}
