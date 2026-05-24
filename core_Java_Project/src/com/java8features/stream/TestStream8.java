package com.java8features.stream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream8 {

	public static void main(String[] args) {
		 List<Integer>l= Arrays.asList(1,2,4,5,6,1,2,1,5,1);
		  System.out.println(l.stream().filter(i->Collections.frequency(l,i)>1)
					 .distinct().collect(Collectors.toList()));
		  
		  
		  List<String>str= Arrays.asList("Java is simple");
		  System.out.println(str.stream().flatMap(s->s.chars()
                  .mapToObj(c -> (char) c)).filter(c->Collections.frequency(str,c)>1)
					 .distinct().collect(Collectors.toList()));
		  
		 
	}

}
