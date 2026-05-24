package com.alltasks;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Taska50CollectionUniqueEle {

	public static void main(String[] args) {
		List<Integer> l = new LinkedList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(20);
		l.add(50);
		l.add(40);
		l.add(20);
		l.add(50);
		l.add(10);
		l.add(60);
		List<Integer> res = new LinkedList<>();
		Iterator<Integer> it = l.iterator();
		while (it.hasNext()) {
			int n = it.next();
			if (!res.contains(n)) {
				res.add(n);
			}
		}
		System.out.println(l);
		System.out.println("------------------------------");
		System.out.println(res);
	}
}
