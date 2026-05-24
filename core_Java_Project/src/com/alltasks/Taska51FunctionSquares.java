package com.alltasks;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Taska51FunctionSquares {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1, 2, 3);
		Function<Integer, Integer> f = (i) -> {
			i= i * i;
			return i ;
		};
		int sum=0;
		for (int i : l) {sum+=f.apply(i);}
		System.out.println(sum);
	}
}
