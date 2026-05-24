package com.strings;

public class StringDemo4 {

	public static void main(String[] args) {
		 String str="   day  starts with coding    ";
		 System.out.println(str.trim());
		 String w[]=str.split("\\s");
		 for(String wo:w) {
			 System.out.println(wo);
		 }
		 System.out.println("******************");
		 String str1="life in hyderabad to short";
		 System.out.println(str1.substring(5));
		 System.out.println(str1.subSequence(5, 11));//startindex+ and lastindex-1
		 StringDemo4 s=new StringDemo4();
		 System.out.println(s.toString());//hashcode
		 System.out.println(w.toString());//hashcode
		 
	}

}
