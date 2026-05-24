package com.java8features;

public class Testj8Multithreading {

	public static void main(String[] args) {
		  Runnable R=()-> {
				 for(int i=0;i<10;i++) {
					 System.out.println("run: "+i);
				 }
			};
			 Thread t=new Thread(R);
			 t.start();	
			 }

}
