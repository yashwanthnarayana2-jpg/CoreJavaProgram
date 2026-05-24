package com.strings;

public class StringLongestPalindhrome {

	public static void main(String[] args) {
		String s="babad";
		//String s="madam daddaddad mom anna";
		String s1="";
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<s.length();j++) {
				String str=s.substring(i,j);
				String rev=new StringBuilder(str).reverse().toString();
				if(str.equals(rev)&& s1.length()<rev.length()) {
					s1=rev;
					
				}
			}
		}
		System.out.println(s1); 
	}

}
