package com.alltasks;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
 

public class Taska50FreqCountHashMap {

	public static void main(String[] args) {
		 String str="Yashwanth";
		 char c[]=str.toCharArray();
		 int max=0;
		 char ch=' ';
		 Map<Character,Integer> map=new HashMap<>();
		 for(char c1:c) {
           map.put(c1,map.getOrDefault(c1,0)+1);
           if(max<map.get(c1) ){
        	   max=map.get(c1);
        	   ch=c1;
        	  
           }
	}
		 System.out.println(map);
		for(Entry<Character,Integer> entry: map.entrySet()) {
			System.out.println(entry);
		}
		 System.out.println("Maxi Char repeated: "+ch);
		
	}
	
}
