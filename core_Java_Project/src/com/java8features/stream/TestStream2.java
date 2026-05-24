package com.java8features.stream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class TestStream2 {

	public static void main(String[] args) {
		 Set<Integer>s=new HashSet<>(Arrays.asList(10,20,40,98,67,75,647,345));
                   Set<Integer>s1=s.stream()
                		   .filter(i->i>100)
                		   .sorted()
                		   .collect(Collectors.toSet());
		    s1.forEach(t -> System.out.println(t));
		 Set<String>ss=new LinkedHashSet<>(Arrays.asList("b","q","c","d","h","y"));
		   Set<String>ss1= ss.stream()
		    .filter(i->i.length()>=1)
		    .distinct().limit(3).sorted()
		    .collect(Collectors.toCollection(LinkedHashSet::new));
		   ss1.forEach(System.out::println);
	}

}
