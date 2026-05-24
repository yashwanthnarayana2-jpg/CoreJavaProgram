package com.collection;

import java.util.NavigableMap;
import java.util.TreeMap;

public class TestNavigableMap {

	public static void main(String[] args) {
		 NavigableMap<String,String> m=new TreeMap<>();
          m.put("AP", "Andhra Pradesh");
          m.put("TG", "Telengana");
          m.put("MP", "Madhya Pradesh");
		  m.put("TN", "Tamil Naidu");
		  m.put("KN","Karanataka");
          m.put("KL", "Kerala");
		  
		  System.out.println(m);//Asc order
		  System.out.println(m.ceilingKey("TG"));//tg<=key
		  System.out.println(m.floorKey("MP"));//key>=mp
		  System.out.println(m.higherKey("TG"));//tg<key
		  System.out.println(m.lowerKey("MP"));//key>mp
		  System.out.println(m.descendingKeySet());
	}

}
