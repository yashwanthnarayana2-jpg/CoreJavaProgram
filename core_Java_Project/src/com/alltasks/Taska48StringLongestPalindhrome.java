package com.alltasks;

import java.util.Arrays;

public class Taska48StringLongestPalindhrome {

	public static void main(String[] args) {
		 String str="madam daddaddad mom anna";
		 String s="";
		  String words []=str.trim().split(" ");
		  System.out.println(Arrays.toString(words));
			  for(String word:words) {
		     String rev=new StringBuilder(word).reverse().toString();
		     if(rev.equals(word) &&  s.length()<rev.length()) {
		    	  s=word;
		     }
		   }   
		 
		System.out.println(s);  
	}
	

}
