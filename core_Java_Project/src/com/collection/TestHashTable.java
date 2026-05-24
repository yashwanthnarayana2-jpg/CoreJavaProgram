package com.collection;
import java.util.Hashtable;
import java.util.Map;
//hashtable: thread safe,Synchronized methods..
//null/duplicate values allows but no key null /duplicate
public class TestHashTable {

	public static void main(String[] args) {
     Map<Integer,Integer> m=new Hashtable<>();
     m.put(1, 100);
     m.put(2, 200);
     m.put(3, 300);
     m.put(4, 400);
     m.put(6, 600);
     m.put(5, 500);
     System.out.println(m);
	}

}
