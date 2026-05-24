package com.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class CollectionDemo1 {

	public static void main(String[] args) {
		 Collection<Integer>num=new ArrayList<>(); 
		 num.add(10); num.add(20); num.add(30); num.add(40); num.add(50);
		 num.add(10); num.add(20); num.add(30); num.add(40); num.add(50);
		 System.out.println(num.size());//10 ele capacity
		 num.add(101);
		 System.out.println(num.size());//10*3/2=>30/2=15
		 List<String>team=new ArrayList<>();
		// team.add(1,"raju");//indexOutOfBound bcz index with 0
		 team.add("abhi");
		 team.add("raj");
		 team.add("ram");
		 System.out.println(team);
		 //team.add(4,"ravi");
		 //System.out.println(team);//indexOutOfBound
		 team.add(3,"pavi");
		 team.add(4,"x");
		 System.out.println(team);
	   
		 team.set(4,"sita");
		 System.out.println(team);
		
		 Iterator<String> it=team.iterator();
	      while(it.hasNext())	{
	    	  System.out.print(it.next()+" ");
	      } 
	}

}
