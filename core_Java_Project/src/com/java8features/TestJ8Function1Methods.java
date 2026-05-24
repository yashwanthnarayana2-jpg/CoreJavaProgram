package com.java8features;
import java.util.function.Function;

public class TestJ8Function1Methods{

	public static void main(String[] args) {
		 Function<Integer,Integer> fi=(i)->{
			return i*i*i; };
		 Function<Integer,Integer> fi1=(i)->{return i*2;};
         System.out.println(fi.andThen(fi1).apply(2));//16 (fi-value to fi1value)
         System.out.println(fi.compose(fi1).apply(2));//64 (fi1-value to fivalue)
         
         Function<String,String> fs=(i)->{return i+i+i;};
         Function<String,String> fs1=(i)->{return i+2;};
         System.out.println(fs.andThen(fs1).apply("a"));
         System.out.println(fs.compose(fs1).apply("a"));
         
         
         
	}

}
