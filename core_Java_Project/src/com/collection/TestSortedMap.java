package com.collection;

import java.util.SortedMap;
import java.util.TreeMap;

//SortedMap: no null values
//not passing null ,null as pairs
//Order follow hashtable
public class TestSortedMap {

	public static void main(String[] args) {
		SortedMap<String, String> m = new TreeMap<>();
		m.put("a", "App");
		m.put("a", "App");
		m.put("b", "bootstrap");
		m.put("y", "yahoo");
		m.put("x", "xml");
		m.put("c", "CSS");
		m.put("d", "Devops");
		System.out.println(m);//asc
		System.out.println("HeadMap: " + m.headMap("c"));
		System.out.println("TailMap: " + m.tailMap("b"));
		System.out.println("SubMap: " + m.subMap("d", "y"));
		System.out.println(m.reversed());
		System.out.println(m.firstEntry());
		System.out.println(m.lastEntry());
		System.out.println(m.pollFirstEntry());
		System.out.println(m.pollLastEntry());
		 
		 

	}

}
