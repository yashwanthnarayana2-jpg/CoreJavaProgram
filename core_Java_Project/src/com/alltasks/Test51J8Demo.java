package com.alltasks;
import java.util.ArrayList;
import java.util.List;
//Write a java program to print List Elements Using forEach Lambda Medium Level 
public class Test51J8Demo {

	public static void main(String[] args) {
		 List<Integer>l=new ArrayList<>();
		 l.add(10);
		 l.add(10);
		 l.add(10);
		 l.add(10);
		 l.add(10);
		 l.forEach(item->System.out.println(item));
		 
		 l.forEach(System.out::print);
	}

}
