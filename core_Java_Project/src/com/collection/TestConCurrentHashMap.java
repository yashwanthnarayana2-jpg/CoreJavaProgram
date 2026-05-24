package com.collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
//ConCurrentHashMap:  as like CopyOnWriteArrayList 
//while iterating adding elements...put elements...one ele put (one copy)..
//not passing null ,null as pairs
//internally uses Hashtable 
public class TestConCurrentHashMap {

	public static void main(String[] args) {
		 Map<Integer,String>m=new ConcurrentHashMap<>();
		 m.put(91, "India");
		 m.put(1, "Austrilia");
		 m.put(92, "Africa");
		 m.put(19, "Egypt");
		 m.put(45, "Antantica");
		 Set<Entry<Integer,String>> entry=m.entrySet();
		 Iterator<Entry<Integer,String>> it=entry.iterator();
         while(it.hasNext()) {
         	System.out.println(it.next());
         	m.put(67,"china");
         }
		 System.out.println(m);
	}

}
