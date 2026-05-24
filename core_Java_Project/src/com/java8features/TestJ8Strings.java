package com.java8features;

import java.util.ArrayList;
import java.util.List;

interface I2 {
	public String dis();

}

interface I3 {
	public ArrayList<String> disp();

}

public class TestJ8Strings {

	public static void main(String[] args) {
		I2 i1 = () -> {
			return "YAshu";
		};
		System.out.println(i1.dis());

		I3 i2 = () -> {
			System.out.println("hii collection");
			return new ArrayList<>(List.of("Abhiluu"));
		};
		System.out.println(i2.disp());

	}
}