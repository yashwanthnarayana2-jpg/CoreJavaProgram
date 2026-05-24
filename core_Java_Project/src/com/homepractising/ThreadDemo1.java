package com.homepractising;
class Thread1 extends Thread{
public void run() {
		 
		System.out.println("hello guys by Threadclass!!");
		System.out.println("Thread1"+Thread.currentThread());
	}
} 
class Thread2 implements Runnable {

	@Override
	public void run() {
		System.out.println("hello guys by Runnable1!!");
		System.out.println("Ruunable1"+Thread.currentThread());
	}
}
class Thread3 implements Runnable{

	@Override
	public void run() {
		System.out.println("hello guys by Runnable by 2!!");
	System.out.println("Ruunable1"+Thread.currentThread());
		
	}
	
}
public class ThreadDemo1 {

	public static void main(String[] args) {
		System.out.println("main started");
		System.out.println("Main class"+Thread.currentThread());
		 Thread1 t1=new Thread1();
		 t1.start();
		 Thread2 t2=new Thread2();
		 Thread t=new Thread(t2);
          t.start();
          Thread3 t3=new Thread3();
 		  Thread th=new Thread(t3);
          th.start();
	}

}
