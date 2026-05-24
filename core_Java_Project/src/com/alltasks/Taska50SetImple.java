package com.alltasks;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Taska50SetImple {
	public static void main(String[] args) throws InterruptedException {
		 Set<Integer> s= new LinkedHashSet<>();
		 s.add(10);
		 s.add(20);
		 s.add(30);
		 s.add(40);
		 s.add(50);
		 Iterator<Integer>itr= s.iterator();
		 while(itr.hasNext())
		 {
		    Thread.sleep(500);
		 System.out.println(itr.next());
		 }
	}
}
