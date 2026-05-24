package com.alltasks;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class Taska50SetSpecificEleRemove {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter element ");
		 int a=sc.nextInt();
         Set<Integer> s= new HashSet<>();
		 s.add(10);s.add(20);s.add(30);s.add(40);s.add(50);s.add(60);
		 Iterator<Integer> it= s.iterator();
	     while(it.hasNext()) {
	    	if(it.next()==a) {
	    		it.remove();
			}	
		}
//		s.remove(a);
		System.out.println(s);
	sc.close();}

}
