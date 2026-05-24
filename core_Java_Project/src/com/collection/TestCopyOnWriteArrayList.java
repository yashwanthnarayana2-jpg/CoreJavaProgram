package com.collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

//CopyOnWriteArrayList is Fail Safe while iterating ele we add ele 
//ele in collections resised and copy one ele its size of collection ,
//if one added ,then ele copies its size of collection
//insertion order...
public class TestCopyOnWriteArrayList {

	public static void main(String[] args) {
		List<Integer> v = new CopyOnWriteArrayList<>();
		v.add(12);
		v.add(14);
		v.add(16);
		v.add(18);
		v.add(20);
		System.out.println("size of collection: "+v.size());
		System.out.println("the ele: "+v);
		Iterator<Integer> it= v.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
			v.add(6);
			v.add(null);
		}
		   System.out.println("resize of collection: "+v.size());
		   System.out.println("final ele: "+v);

	}

}
