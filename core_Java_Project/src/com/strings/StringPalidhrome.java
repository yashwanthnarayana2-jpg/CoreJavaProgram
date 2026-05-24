package com.strings;

public class StringPalidhrome {

	public static void main(String[] args) {
		 String s="madam";
		 String rev="";
		 for(int i=s.length()-1;i>0;i--) {
			 rev=rev+s.charAt(i);
		 }
		 if(s.equals(rev)) {
			 System.out.println("palindhrome");
		 }
		 if(s.contains(rev)){
			 System.out.println("palindhrome");
		 }
		 else {
			 System.out.println("not palindhrome");
		 }

	}

}
