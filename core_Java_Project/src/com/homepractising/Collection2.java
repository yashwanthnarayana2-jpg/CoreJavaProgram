package com.homepractising;

import java.util.ArrayList;
import java.util.List;

public class Collection2 {

	public static void main(String[] args) {
		 List <Integer> l= new ArrayList<>();
		 l.add(10);
		 l.add(20);
		 l.add(30);
		 l.add(40);
		 l.add(50);
		 l.add(60);
		 System.out.println(l);
		 l.set(1,90);
		 System.out.println(l);
		 List<String> s=new ArrayList<>();
		 s.add("pradeep");
		 s.add("abhiluu");
		 s.add("abhiluu");
		 
		 s.add("yashu");
		 s.replaceAll(st->st.equals("abhiluu")? "pavi":st);
		  
	}
}
