package com.alltasks;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class Taska50RomanNum {

	public static void main(String[] args) {
		 Map<Integer,String> r=new LinkedHashMap<>();
		 r.put(1000,"M");
		 r.put(900,"CM");
		 r.put(500,"D");
		 r.put(400,"CD");
		 r.put(100,"C");
		 r.put(90,"XC");
		 r.put(50,"L");
		 r.put(40,"XL");
		 r.put(10,"X");
		 r.put(9,"IX");
		 r.put(5,"V");
		 r.put(4,"IV");
		 r.put(1,"I");
//		 r.forEach((key,value)->System.out.println(key+" "+value));
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter any number: ");
		 int num=sc.nextInt();
		 int n=num;
		 StringBuilder romn=new StringBuilder("");
		  for(Entry<Integer,String>entri: r.entrySet()) {
			  while(num>=entri.getKey()) {
				  romn=romn.append(entri.getValue());
				  num=num-entri.getKey();
			  }
		  }
		 
		 System.out.println("The Roman number of "+ n +":"+romn);
	     sc.close();
		 }

}
