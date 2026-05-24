package com.alltasks;

public class Taska48LongestSubStrWoReapeating {

	public static void main(String[] args) {
		 String str="abcabcbb";
		 String res1="";
		 for(int i=0;i<str.length();i++) {
		 if(res1.indexOf(str.charAt(i))==-1) {
			 res1+=str.charAt(i)+"";
		 }
	}
		System.out.print(res1);
	}
}
