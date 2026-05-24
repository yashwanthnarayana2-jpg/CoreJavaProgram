package com.collection;
import java.util.Iterator;
import java.util.Vector;
//order is insertion order
//addElement()
//indexOf() is O(1) due to Random Access(M.I) implements 
public class TestVectorList {

	public static void main(String[] args) throws InterruptedException {
		 Vector<Integer> v= new Vector<>();
		 Vector<String> v1=new Vector<>();
		 v.add(1);//0
		 v.add(2);//1
		 v.addElement(3);//2
		 v.add(5);//3
		 v.add(2);//4
		 v.add(2);//5
		 v.addElement(4);//6
		 System.out.println(v);
		 Iterator<Integer> it= v.iterator();
		  while(it.hasNext()) {
			  System.out.println(it.next());
			  //Thread.sleep(1000);
		  }
		  System.out.println(v1.lastIndexOf("2"));//-1
		  System.out.println("**********************");
		  System.out.println(v.size());
		  //index based it checks gives output as position of obj
		  //if index not found then its get indexoutofboundsexception..
		  System.out.println(v.indexOf(2));//2
		  System.out.println(v.indexOf(2,4));
		  System.out.println("**********************");
		  v1.add("pavitra");
		  v1.add("aslesha");
		  v1.add("pradeep");
		  v1.add("raj");
		  v1.add("yash");
		  System.out.println(v1);
		  System.out.println(v1.indexOf("raj",2));
		  //index based it checks gives output as position of obj
		  //if index not found then its get indexoutofboundsexception..
		  System.out.println(v1.lastIndexOf("yash"));
	}

}
