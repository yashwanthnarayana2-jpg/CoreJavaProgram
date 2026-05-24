package com.collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

//HashMap vs IdentityHashMap
//HashMap uses .equals method internally, .equals() checks content of object
//IdentityHashMap uses == operator internally,==operator checks reference of object
public class TestIdentityHashMap {

	public static void main(String[] args) {
		//secanario-1:hashmap replace with newly dated values for keys
		 Map<String,String> h=new HashMap<>();
           String s1="yashu";
           String s2=new String("yashu");
           System.out.println(s1.equals(s2));
           h.put(s1,"Java");
           h.put(s2,"Python");
           System.out.println(h);//yashu=python
           
           //Secanario-2:identityHashMap not replaces ,reference is false
           Map<String,String> i=new IdentityHashMap<>();
           String s11="yashu";
           String s12=new String("yashu");
           System.out.println(s11==s12);//false
           i.put(s11,"Java");
           i.put(s12,"Python");
           System.out.println(i);//yashu=java,yashu=python
           
         //Secanario-2.1:identityHashMap replaces reference are true
           Map<String,String> i1=new IdentityHashMap<>();
           String s21="yashu";
           String s22="yashu";
           System.out.println(s21==s22);//true
           i1.put(s21,"Java");
           i1.put(s22,"Python");
           System.out.println(i1);//yashu=python
           
           ////secanario-1.1:hashmap replace with newly dated values for keys
           Map<String,String> h1=new HashMap<>();
           String s3="yashu";
           String s4="yashu";
           System.out.println(s3.equals(s4));
           h1.put(s3,"Java");
           h1.put(s4,"Python");
           System.out.println(h1);//yashu=python
           
           
	}

}
