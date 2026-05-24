package com.java8features;
import java.util.function.Consumer;
//Consumer->accept(T,t),in paramters,out returns int,string
public class TestFIConsumer {
	public static void main(String[] args) {
		 Consumer<String> c1=(s)->System.out.println(s);
	     c1.accept("java");
		 Consumer<Integer> ci=i->System.out.println(i*i*i);
		 ci.accept(10);

	}

}
