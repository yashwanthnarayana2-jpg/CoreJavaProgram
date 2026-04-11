package com.strings;

public class StringWordsReverse {

	public static void main(String[] args) {
		 String s="eat sleep java repeat";
		 String [] word=s.split(" ");
		  for(String w:word) {
			  String rev="";
			   for(int i=w.length()-1;i>=0;i--) {
				   rev=rev+w.charAt(i);
			   }
			   System.out.print(rev+" ");
		  }
	}

}
