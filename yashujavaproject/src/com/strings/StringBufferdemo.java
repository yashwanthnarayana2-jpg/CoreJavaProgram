package com.strings;

public class StringBufferdemo {

	public static void main(String[] args) {
		String s = "yash";
		s = s.concat("java");
		String s1="yash java";
		System.out.println(s);
		System.out.println(s=="yash java");
		System.out.println(s.equals(s1));
		System.out.println(s1=="yash java");
		System.out.println("-------------------------------");
		// by default capacity 16
		// append then its initial*2+2
		StringBuffer sb = new StringBuffer("Yashwant");
		System.out.println(sb);
		System.out.println(sb.capacity());//16
		System.out.println("-------------------------------");
		StringBuffer sb1 = new StringBuffer();
		sb1.append("YashwantYashwant");
		System.out.println(sb1.capacity());//16
		System.out.println("-------------------------------");
		StringBuffer sb2 = new StringBuffer();
		sb2.append("YashwantYashwanth");//17->16*2+2=34
		sb2.append("YashwantYashwanthYashwanth");//34*2+2=70
		System.out.println(sb2.capacity());
		StringBuffer sb3 = new StringBuffer();
		sb3.append("YashwantYashwantYashwantYashwantYashwant");//34+7
		System.out.println(sb3.capacity());
         
	}

}
