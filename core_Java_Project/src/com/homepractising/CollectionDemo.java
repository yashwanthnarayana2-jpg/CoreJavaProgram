package com.homepractising;

 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

 

public class CollectionDemo {

	public static void main(String[] args) {
		 int arr[]= {1,2,2,7,3,4,6,5};
		 //Convert Array to Collection
		 Collection<Integer>num=new ArrayList<>();
		 for(int n:arr) {
			 num.add(n);
		 }
		 System.out.println(num);
		 //Convert Collection to Array
		 Collection<Integer>num1=new ArrayList<>();
		 num1.addAll(num);
		Object ob[]= num.toArray();
		for(Object n:ob) {
			  System.out.print(n+" ");
		 }
		 Integer arr1[]= {1,2,3,3,4,5,10};
	      List<Integer>y=new ArrayList<>(Arrays.asList(arr1));
	     
	      List<Integer>y2=new LinkedList<>(Arrays.asList(arr1));

	}

}
