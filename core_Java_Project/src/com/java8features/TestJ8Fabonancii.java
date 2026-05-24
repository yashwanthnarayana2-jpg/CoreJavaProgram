package com.java8features;

interface I1{
	public void show(int n);
}

public class TestJ8Fabonancii {

	public static void main(String[] args) {
		 I1 i1=(n)->{	
			 int n1=0,n2=1;
			 System.out.print(n1+" "+n2);
			 int i=0;
			 while(i<n) {
			 int n3=n1+n2;
			 System.out.print(" "+n3);
			 n1=n2;
			 n2=n3;
			 i++;}
		 };
        i1.show(10);
	}

}
