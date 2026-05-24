package com.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMap {

	public static void main(String[] args) {
		String str = "programming";
		int max=0;
		char maxchar=' ';
		char ch[] = str.toCharArray();
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < ch.length; i++) {
			if (map.containsKey(ch[i])) {
				map.put(ch[i], map.get(ch[i]) + 1);
			} else {
				map.put(ch[i], 1);
			}
		
		if(max<map.get(ch[i]))
		{
			 max=map.get(ch[i]);
			 maxchar=ch[i];
		}
	}
	//map{}
	System.out.println(map);
	//map{} to set[]
	Set<Entry<Character,Integer>> s= map.entrySet();
	for(Entry<Character,Integer>s1:s) {
		System.out.println(s1);
	}
	System.out.println(maxchar );	
	}

}
