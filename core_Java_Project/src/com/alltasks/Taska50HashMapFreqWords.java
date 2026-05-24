package com.alltasks;
import java.util.HashMap;
import java.util.Map;

public class Taska50HashMapFreqWords {

	public static void main(String[] args) {
		 String s = "java java is simple by srikanth sir";
		 Map<String,Integer> m=new HashMap<>();
		 int max=0;
		 String st=" ";
		 String words[]=s.split(" ");
		 for(String word:words) {
			 m.put(word,m.getOrDefault(word,0)+1);
			 if(max<m.get(word)) {
				 max=m.get(word);
				 st=word;
			 }
		 }
		 for(Map.Entry<String, Integer> ent:m.entrySet())
         System.out.println(ent);
	
	System.out.println("Max word repeat: "+st);
	}
	

}
