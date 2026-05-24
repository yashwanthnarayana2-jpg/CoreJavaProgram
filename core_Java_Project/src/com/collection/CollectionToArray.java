package com.collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;

public class CollectionToArray {

	public static void main(String[] args) {
		//collection to array
		 Collection<Integer> c=new ArrayList<>();
		 c.add(10);c.add(20);c.add(30);c.add(40);
		 Object[] a=c.toArray();
		 System.out.println(Arrays.toString(a));
		// Array to Collection 1
		 String arr[]= {"A","B","C","D"};
		 Collection<String> c1=Arrays.asList(arr);
		 //c1.add("pavan");
		 System.out.println(c1);
		// Array to Collection 2
		 Collection<String> c2=	new LinkedList<>(Arrays.asList(arr));
		 System.out.println(c2);
		 c2.add("pavan");
		 System.out.println(c2);
		 
	}

}
