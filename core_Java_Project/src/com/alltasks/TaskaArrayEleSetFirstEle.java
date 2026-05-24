package com.alltasks;

import java.util.LinkedHashSet;
import java.util.Set;

public class TaskaArrayEleSetFirstEle {

	public static void main(String[] args) {
		int arr[]= {1,3,5,4,2,5,1,5,6};
		Set<Integer> s=new LinkedHashSet<>();
		for(int a:arr) {
			if(s.contains(a)) {
				System.out.println(a);
				break;
			}
		
			s.add(a);
		}
		
	}

}
