package com.homepractising;

import java.util.concurrent.atomic.AtomicInteger;

public class TestJoinThreads extends Thread {

	static AtomicInteger count = new AtomicInteger(0);
    public void run() {
        for(int i = 0; i < 1000; i++) {
            count.getAndIncrement();
        }
    }

    public static void main(String[] args) throws Exception {

    	 TestJoinThreads t1 = new  TestJoinThreads();
    	 TestJoinThreads t2 = new  TestJoinThreads();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(count);
    }
}