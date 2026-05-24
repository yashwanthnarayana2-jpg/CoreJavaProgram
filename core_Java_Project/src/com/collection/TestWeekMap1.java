package com.collection;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
//hashmap vs weakhashmap
//HashMap is Strong ...bcz HashMap dominates the Garbage Collector...
//WeakHashMap is week...bcz garbage collector dominates weakHashmap
class Stud{
	@Override
	public String toString() {
		return "student";
		
	}
	@Override
	protected void finalize() throws Throwable {
	     System.out.println("Finalise method");
	}
 
}
public class TestWeekMap1 {
	public static void main(String[] args) {
		//its eligible for gc
		  Map<Object,String> w=new WeakHashMap<>();
		  System.out.println("WeakHash");
		  Stud st=new Stud();
          w.put(st, "abhilluu");
          System.out.println(w);
          st=null;
          System.gc();
          System.out.println(w);
        //its not  eligible for gc
          Map<Object,String> h=new HashMap<>();
          System.out.println("Hash");
		  Stud st1=new Stud();
		  h.put(st1, "yashuu");
		  System.out.println(h);
          st1=null;
          System.gc();
          System.out.println(h);
	}

}
