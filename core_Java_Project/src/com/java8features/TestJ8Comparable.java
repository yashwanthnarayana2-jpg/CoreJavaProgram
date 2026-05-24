package com.java8features;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Stud {
	int sid;
	String sname;

	Stud(int sid, String sname) {
		this.sid = sid;
		this.sname = sname;
	}
	 Comparable<Stud> c=new Comparable<>() {

		@Override
		public int compareTo(Stud o) {
			// TODO Auto-generated method stub
			return 0;
		}
		
	 };
	
	
	Comparator<Stud> c1=new Comparator<>() {

		@Override
		public int compare(Stud o1, Stud o2) {
			// TODO Auto-generated method stub
			return 0;
		}
 
	};
}
public class TestJ8Comparable {

	 void main(String[] args) {
		 List<Stud> l=new ArrayList<>();
		 Stud s1=new Stud(1,"a");
		 Stud s2=new Stud(2,"b");
		 Stud s3=new Stud(3,"c");
		 System.out.println(l);
		// Collections.sort(l);
}}