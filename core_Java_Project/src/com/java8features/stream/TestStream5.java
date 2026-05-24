package com.java8features.stream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class TestStream5 {

	public static void main(String[] args) {
		 Set<String>s=new HashSet<>(Arrays.asList("ravi","raju","bunnty","venkat","suri","ram","sita"));
         Set<String>s1=s.stream().map(i->i+"-AKP").collect(Collectors.toSet());
		 s1.forEach(System.out::println);
	}
}
