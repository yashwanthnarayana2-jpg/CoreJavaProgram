package com.strings;

public class StringSpamCount {

	public static void main(String[] args) {
		 String s="hello";
		  boolean f=false;
		 for(int i=0;i<s.length()-1;i++) {
			  
		     if(s.charAt(i)==s.charAt(i+1)) {
		    	 f=true;
		    	 break;
		     }
		 }
		 if(f) {
			 System.out.println("spam");
		 }
		 else {
			 System.out.println("no spam");
		 }
	}
	}

