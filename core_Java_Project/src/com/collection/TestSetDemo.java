package com.collection;

import java.util.HashSet;
import java.util.Set;

public class TestSetDemo {

	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();
		s.add(10);//10%16=>10
		s.add(20);//20%16=>4
		s.add(30);//14
		s.add(40);//8
		s.add(50);//2
    System.out.println(s);
    Set<Integer> s1 = new HashSet<>();
    // if ele morethan threshold value capacity will doubled
    //16*0.75=>12 more than 12 elements 16*2=32
	s1.add(10);// 32%10
	s1.add(20);// 32%20
	s1.add(30);// 32%30
	s1.add(40);//32%40
	s1.add(50);//32%50
	s1.add(9);//32%9
	s1.add(1);// 
	s1.add(18);//
	s1.add(16);//
	s1.add(15);//
	s1.add(11);// 
	s1.add(21);// 
	s1.add(31);// 
	s1.add(26);//  
	s1.add(17);//
	System.out.println(s1);
	}
 
}
