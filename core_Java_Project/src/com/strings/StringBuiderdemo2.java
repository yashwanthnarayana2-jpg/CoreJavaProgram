package com.strings;

public class StringBuiderdemo2 {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer();
		sb.append("YashwantYashwant");//
		System.out.println(sb.capacity());//16
		sb.ensureCapacity(10);//>16->16
		System.out.println(sb.capacity());//16
		sb.ensureCapacity(17);//<16->34
		System.out.println(sb.capacity());
		sb.ensureCapacity(35);//<34->70
		System.out.println(sb.capacity());
		sb.ensureCapacity(71);//<70->142
		System.out.println(sb.capacity());

	}

}
