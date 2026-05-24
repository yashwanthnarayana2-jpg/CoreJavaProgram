package com.homepractising;

public class ThreadSleep {

	public static void main(String[] args) throws InterruptedException {
		 for(int i=1;i<=10;i++) {
			 Thread.sleep(1000);
			 Thread thread = new Thread();
			 thread.interrupt();
			 System.out.println("main"+i);
			 
			 
			 
		 }

	}

}
