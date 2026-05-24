package com.java8features;
import java.util.function.Supplier;
//supplier->get() only return values,no paramters
public class TestFISupplier {
	public static void main(String[] args) {
		 Supplier<String> s=()->{
			 String s1="yash";
			 return s1;
		 } ;
   System.out.println(s.get());
	}
}
