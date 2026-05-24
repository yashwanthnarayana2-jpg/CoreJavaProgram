package com.java8features;
@FunctionalInterface
interface in2{
	void Addition(int a, int b);
}
@FunctionalInterface
interface in3{
	double power(int p);
}

public class TestJ8Addition {

	public static void main(String[] args) {
		 in2 i=(a,b)->System.out.println(a+b);
		 i.Addition(4,5);
		 
		 in3 i1=(p)->{return p*p;};
		 System.out.println(i1.power(100));
	}

}
