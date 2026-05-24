package com.collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
//Comparator
class Java {
	int jId;
	String jCore;
	String jAdv;

	Java(int jId, String jCore, String jAdv) {
		this.jId=jId;
		this.jCore=jCore;
		this.jAdv=jAdv;
		
	}
	public String toString() {
		return "Java[ jId:"+jId+" jCore:"+jCore+" jAdv:"+jAdv +" ]";
	}
	 

}

public class TestComparator {

	public static void main(String[] args) {
   
		Java j1=new Java(1,"Constructor","Servlet");
		Java j2=new Java(2,"Methods","Spring-core");
		Java j3=new Java(3,"Array","Springboot");
		Java j4=new Java(4,"Collection","Spring-content");
		Java j5=new Java(5,"Multithreading","Spring-CRUD");
		
		List<Java> code=new LinkedList<>();
		//without Overriding toString method then its Address of Object (pack full name)
		//System.out.println(code);
		code.add(j1);
		code.add(j2);
		code.add(j3);
		code.add(j4);
		code.add(j5);
		Comparator<Java> c= new Comparator<>() {
			@Override
			public int compare(Java o1, Java o2) {
				return o1.jCore.compareTo(o2.jCore);
			}
			
		};
		//comparator expecting two parmeters(sort,comparator)
	Collections.sort(code,c);
		for(Java j:code) {
			System.out.println(j);
		}
		
	}

}
