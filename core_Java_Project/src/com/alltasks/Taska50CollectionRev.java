package com.alltasks;

import java.util.ArrayList;
import java.util.List;

public class Taska50CollectionRev {

	public static void main(String[] args) {
		 List<Integer> l=new ArrayList<>();
		 l.add(10);l.add(20);l.add(30);l.add(40);l.add(50);l.add(60);
         System.out.println(l);
         
         int j=l.size()-1;
//         List<Integer> n= new ArrayList<>();
         for(int i=0;i<=j/2;i++,j--) {
//        	 System.out.println(i);
         int temp=l.get(i);
         l.set(i,l.get(j));
         l.set(j, temp);
         }
         System.out.println(l);
         
         
	}

}
