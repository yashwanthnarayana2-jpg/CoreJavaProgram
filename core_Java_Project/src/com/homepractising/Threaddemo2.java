package com.homepractising;
class Threads1 extends Thread{
	public void run() {
		System.out.println("hello iam run1");
	}
	
}
class Threads2 implements Runnable{
	public void run() {
		System.out.println("hello iam Runnable run");
	}
	
	
}
class Threads3 extends Thread{
	public void run() {
		System.out.println("hello iam run3");
	}
	
	
}

public class Threaddemo2 {
	

	public static void main(String[] args) {
		Threads1 th1=new Threads1();
		th1.start();
		Threads2 th2=new Threads2();//by implements Runnable
		//The method start() is undefined for the type Threads2
		//th2.start();
		Thread t=new Thread(th2);
		//class expecting a obj ref of runable class implents
		 t.start();
		 
	}

}
