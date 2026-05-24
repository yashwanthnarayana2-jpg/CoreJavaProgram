package com.homepractising;

public class TaskaVarArgs {

	public static void main(String[] args) {
		TaskaVarArgs t = new TaskaVarArgs();
		t.add(1);
		t.add(1, 2);
		t.add(1,2,3);
		t.add(1,2,3,4 );
		t.add(1,2,3,4,5 );
	}

	void add(int b,int... arg) {
		for (int s : arg) {
			System.out.println(s+" ");
		}
		System.out.println("------------");
	}
}
