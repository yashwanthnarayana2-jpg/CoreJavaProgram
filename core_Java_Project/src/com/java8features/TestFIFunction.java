package com.java8features;
import java.util.function.Function;
//function->apply(T,t) in paramters,out returns int
public class TestFIFunction {
	public static void main(String[] args) {
		System.out.println("***String,Integer***");
		 Function<String,Integer> f=st->st.length();
		 System.out.println(f.apply("java"));
		 
		 System.out.println("***Integer,Integer***");
		 Function<Integer,Integer> fi=i->i*i*i*i;
		 System.out.println(fi.apply(10000));
		 
		 

	}

}
