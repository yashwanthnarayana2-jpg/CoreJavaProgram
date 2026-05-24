package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionDemo {

	public static void main(String[] args) {
		 Collection<Integer>team1= new ArrayList<>();
	team1.add(10); team1.add(20); team1.add(30); team1.add(40); team1.add(50);
	List<Object>team=new ArrayList<>();
	team.add(10);
	System.out.println(team.hashCode());//31*1+10=41
	team.add("P");
	System.out.println(team.hashCode());//31*41+80=1351
	team.add("A");
	System.out.println(team.hashCode());//31*1351+65
	System.out.println(team.isEmpty());
	System.out.println(System.identityHashCode(team));
	System.out.println(team.toString());
	System.out.println("******************************");
	System.out.println(team1.hashCode());
	System.out.println(team1.isEmpty());
	System.out.println(System.identityHashCode(team1));
	}


}
