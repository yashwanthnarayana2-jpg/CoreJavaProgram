package com.strings;

public class StringDemo2 {

	public static void main(String[] args) {
		 String s="suresh";
		 String s1="umesh";
		 String st="java is simple at vcube";
		 String st1="java";
		 String st2=new String("java");
		 String st3="Java";
		 System.out.println(s1.compareTo(s));
		 System.out.println(s.compareTo(s));
		 System.out.println(st.compareTo(st1));
		 System.out.println(s.lastIndexOf("esh"));
		 System.out.println(st.lastIndexOf('a',2));
		 char ch[]= {'I','L','J','a','v','a'};
		 System.out.println(String.copyValueOf(ch));
		 System.out.println(st1.equals(st2));
		 System.out.println(st1.contentEquals(st2));
		 System.out.println(st1.equalsIgnoreCase(st3));
		 System.out.println(s.concat(s1));
		 

	}

}
