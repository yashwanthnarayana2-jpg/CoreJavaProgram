package com.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Vector;
import java.util.stream.Collectors;

public class TestStreamvector7 {

	public static void main(String[] args) {
		 List<String> v = new Vector<>(Arrays.asList("2","2","2","8"));
         System.out.println(v.stream().collect(Collectors.toList()));
	}

}
