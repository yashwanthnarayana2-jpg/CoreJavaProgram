package com.strings;

public class StringLongestWord {

	public static void main(String[] args) {
		 String str="java is simple";
		 String words[]=str.split(" ");
		 String max="";
		 for(String word:words) {
			    if(word.length()>max.length()) {
				     max=word;
		  	}}
		  System.out.print("longest Sentence:"+max);
	}}


