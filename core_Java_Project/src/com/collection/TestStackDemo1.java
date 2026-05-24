package com.collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Stack;
 
//Stack following a LastInFirstOut 
//last ele is first and first ele is last
public class TestStackDemo1 {

	public static void main(String[] args) {
		 //List<Integer> l= new Stack<>();
		 //Vector<Integer>v=new Stack<>();
		 //Stack follow LIFO
		 Stack<Integer> s= new Stack<>();
		 System.out.println(s.isEmpty());
		 //emptyStackException no elements in stack for peek,pop methods
		 //System.out.println(s.peek());
		 //emptyStackException no elements in stack
		 //System.out.println(s.pop());
		 s.push(1);
		 s.push(10);
		 s.push(11);
		 s.push(100);
		 s.push(110);
		 Iterator<Integer> it= s.iterator();
		 while(it.hasNext()) {
			    System.out.println(it.next());
			}
		 Enumeration<Integer> e = s.elements();
		 while(e.hasMoreElements()) {
			 System.out.println(e.nextElement());
		 }
		 System.out.println(s);
		 System.out.println("search ele:"+s.search(1));//5-> first at last
		 System.out.println("search ele:"+s.search(110));//1->last at first
		 System.out.println("the pop ele is: "+s.pop());//110
		 System.out.println("now peek ele is: "+s.peek());
		 System.out.println(s.isEmpty());
		 System.out.println(s);
		 System.out.println(s.indexOf(11));
	}

}
