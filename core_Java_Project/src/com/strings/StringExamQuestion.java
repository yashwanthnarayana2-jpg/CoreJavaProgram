package com.strings;
//input "I love java"
//output "I Love Java"
public class StringExamQuestion {

	public static void main(String[] args) {
		 String s="I Love Java";
		 String vowel="aeiou";
		 for(int i=0;i<s.length();i++) {
		 if(vowel.indexOf(s.charAt(i))!=-1) {
			 s=s.replace("L", "L");
			 s=s.replace("v","v");
			 s=s.replace("J", "j");
		 }
		 else {
			 s=s.replace("o", "p");
			 s=s.replace("e","b");
			 s=s.replace("a","s");
			 s=s.replaceFirst("I", "I");
		 }
	}
		 System.out.println("\""+s+"\"");

}}
