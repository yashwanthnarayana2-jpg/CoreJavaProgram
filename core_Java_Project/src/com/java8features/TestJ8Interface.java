package com.java8features;
interface ii1{
	public void meth();
}
interface ii2 extends ii1{
	
}
public class TestJ8Interface {

	public static void main(String[] args) {
		 ii2 i=()->{
			 System.out.println("this Inheritance");
		 };
        i.meth();
	}

}
