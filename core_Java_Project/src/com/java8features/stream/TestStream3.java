package com.java8features.stream;
import java.util.Map;
import java.util.stream.Collectors;

public class TestStream3 {

	public static void main(String[] args) {
		 Map<Integer,String>m=Map.of(10,"a",
				 1,"a",2,"b");
            Map<Integer,String>ms=
            		m.entrySet().stream().limit(2).collect(Collectors.toMap(i -> i.getKey(),
                     i -> i.getValue()));
            System.out.println(ms);
	}
	

}
