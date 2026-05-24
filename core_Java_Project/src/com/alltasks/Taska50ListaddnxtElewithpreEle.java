package com.alltasks;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Taska50ListaddnxtElewithpreEle {
	
	
	
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		List<String> l=new LinkedList<>();
//		l.add("python");
//		l.add("c");
//		l.add("c++");
//		l.add("sql");
//		l.add("java");
//		l.add("python");
		for(int i=0;i<5;i++) {
			l.add(sc.next());
			
		}
		
		for(int i=0;i<l.size();i++) {
			if(l.get(i).equalsIgnoreCase("python")) {
				 l.add(i+1, "java");
			}
		}
		System.out.println(l);
		sc.close();
	}
	
	

}
