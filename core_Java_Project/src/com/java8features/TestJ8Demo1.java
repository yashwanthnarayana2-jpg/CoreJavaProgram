package com.java8features;
//Lambda Expression depends on Functional Interface..
//lambda exp:used for reduce the code/ consize the code in simple format
@FunctionalInterface
interface in1{
	void method1();
	default void method() {
		
	}
}
//class c1 implements in1{
//	@Override
//	public void method1() {
//		 System.out.println("Hello!!");
//	}	
//}
public class TestJ8Demo1 {

	public static void main(String[] args) {
		 in1 i1=()->System.out.println("Hello java features!!");
         i1.method1();
         i1.method();
	}

}
