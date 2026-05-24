package com.casestudy;

import java.util.Scanner;

public class CaseStudya13 {

	public static void main(String[] args) {
		String str="I am confident about my exam preparation. She is confident that she will get the job. He spoke confidently in front of the audience. Practice makes you more confident, I feel confident in my programming skills";
	     //String str="abc";
		//length of string
		System.out.println("length:"+str.length());
		
	//count of characters
		int cc=0;
		char ch[]=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
		  cc++;
		}
		 System.out.println("Character count:"+cc);
	 //words count 
		 int wc=0;
		 String words[]=str.split(" ");
		 for(int i=0;i<words.length;i++) {
			   wc++;
			}
		 System.out.println("words count:"+wc);
	
	//Sentence count
		 int sc=0;
		 String sen[]=str.split("[!,?,.]+");
		 for(int i=0;i<sen.length;i++) {
			 if(!str.trim().isEmpty()) {
			   sc++;
			}}
		 System.out.println("Sentence count:"+sc);
		 
		 //frequency count
		 boolean visit[] =new boolean[str.length()];
		 for(int i=0;i<str.length();i++) {
			 if(Character.isLetter(str.charAt(i))){
			 int freqcount=0;
			 if(visit[i]) {
				 continue;
			 }
			 for(int j=0;j<str.length();j++) {
				 if(Character.isLetter(str.charAt(i))){
				 if(str.charAt(i)==str.charAt(j)) {
					 freqcount++;
					 visit[j]=true; 
				 } 
			 }}
   System.out.println("Occurance of "+str.charAt(i)+":"+freqcount+"times");
		 }}
	 //shortest and longest
		String lw=words[0];
		String slw=words[0];
		String sw=words[0];
		String ssw=words[0];
		 
		for(String word:words) {
		if(word.length()>lw.length())
		{
			lw=word;
		}
		if(word.length()<sw.length() && word.length()>0)
		{
			sw=word;
		}
		}
		System.out.println("longest word:"+lw);
		System.out.println("shortest word:"+sw);
		for(String word:words) {
			if(word.length()>lw.length())
			{
				slw=lw;
				lw=word;
			}
		 else if(word.length() > slw.length() && word.length() != lw.length()) {
			slw=word;	
			}
			}
		System.out.println("second longest:"+slw);
		for(String word:words) {
			
			if(sw.length()<word.length()) {
				ssw=sw;
				sw=word;
			}
			else if(word.length()<ssw.length() && word.length()>sw.length()) {
				ssw=word;
			}	
		}
		System.out.println(ssw);
		
		//exist in words
		 Scanner sn=new Scanner(System.in);
		 System.out.println("enter word to search");
		 String str1=sn.next();
		 if(str.contains(str1)) {
			 System.out.println("found!!");
		 }
		 else {
			 System.out.println("not found!!");
		 }
		 
		
	sn.close();	 
	}

}
