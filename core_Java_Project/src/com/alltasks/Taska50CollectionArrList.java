package com.alltasks;

import java.util.ArrayList;
import java.util.Collection;

public class Taska50CollectionArrList {

	public static void main(String[] args) {
		 Collection<Integer>num1= new ArrayList<>();
		 num1.add(10);
		 num1.add(20);
		 num1.add(40);
		 num1.add(50);
		 num1.add(30);
		 num1.add(60);
		 Collection<Integer>num2= new ArrayList<>();
		 num2.add(100);
		 num2.add(10);
		 num2.add(110);
		 num2.add(20);
		 num2.add(140);
		 num2.add(150);
		 Collection<Integer>num3= new ArrayList<>();
		 num3.add(300);
		 num3.add(360);
		 num3.add(10);
		 num3.add(20);
		 num3.add(340);
		 num3.add(350);
		 Collection<Integer>res=new ArrayList<>(num1);
		 res.retainAll(num2);
		 res.retainAll(num3);
		 System.out.println(num1.size());
		 System.out.println(num2.size());
		 System.out.println(num3.size());
		 if(res.isEmpty()) {
			 System.out.println("no common elements");
		 }
		 else {
			 System.out.println("common elements:"+res);
		 }
		 
	}
}
