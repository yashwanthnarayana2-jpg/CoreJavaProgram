package com.java8features;

import java.util.Optional;

public class OptionalClassdemo {

	public static void main(String[] args) {
//		 String st=null;
//		 System.out.println(st.length());
		 Optional<String>str= Optional.ofNullable(null);
		 System.out.println(str.orElse("default"));
		 System.out.println(
				 str.orElseThrow());

	}

}
