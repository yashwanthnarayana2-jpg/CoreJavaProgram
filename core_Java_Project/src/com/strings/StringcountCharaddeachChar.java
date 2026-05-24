package com.strings;
//compression aaabbcc-->a3b2c2
public class StringcountCharaddeachChar {

	public static void main(String[] args) {
		 String str="aaaabbcc";
		 String res="";
		 int count=1;
		 for(int i=0;i<str.length();i++) {
			 if(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)) {
				 count++;	 
			 }
			 else {
				 res=res+str.charAt(i)+count;
				 count=1;
			 }
		 }
      System.out.println(res);
	}
}
