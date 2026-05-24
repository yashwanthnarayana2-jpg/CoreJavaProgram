package com.strings;
//decompression a3b2c3-->aaabbcc
public class StringCharPrintCountChar {
	public static void main(String[] args) {
		 String str="a1b2c2";
		 String res="";
		 for(int i=0;i<str.length();i++) {
			 char c=str.charAt(i);
			 i++;
			 int count= str.charAt(i)-'0';
			 for(int j=0;j<count;j++) {
				 res=res+c;
			 }  
		 }
          System.out.println(res);
	}

}
