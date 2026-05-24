package com.homepractising;

class Code extends Thread{
	//only extends Thread thread may not created
	@Override 
	public void run() {
		System.out.println("iam run method in code class");
	}
	//no start method override 
	public void start() {
		System.out.println("iam start method");
		System.out.println(Thread.currentThread());
	}
	
}
class Debug extends Thread{
	public void run() {
		System.out.println("iam run method in Debug class");
		System.out.println(Thread.currentThread());
	}
}
 
public class ThreadDemo3 {

	public static void main(String[] args) {
		System.out.println("main start");
		System.out.println(Thread.currentThread());
		 Code c=new Code();
		 //start() cnot override only used start thread and creates Thread
		//c.start();
		 c.start();
		 //normal method calling no thread create its main thread only
         c.run();
         System.out.println("**********************");
         //creates new Thread
         Debug d=new Debug();
         d.start();
	}

}
