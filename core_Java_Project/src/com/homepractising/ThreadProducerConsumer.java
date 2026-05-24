package com.homepractising;

class Resource {
	int a = 0;

	void put(int a) {
		this.a = a;
		System.out.println("Product PUT" + a);
	}

	void get() {
		System.out.println("Consume GET " + a);
	}
}

class Producer implements Runnable {
	Resource r;

	Producer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();
	}

	@Override
	public void run() {
		int i = 0;
		try {
			while (true) {
				r.put(i++);
				Thread.sleep(100);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}

class Consumer implements Runnable {
	Resource r;

	Consumer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");
		t.start();
	}

	@Override
	public void run() {
		while (true) {
			try {
				r.get();
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class ThreadProducerConsumer {

	public static void main(String[] args) {
		System.out.println("main method");
		Resource r = new Resource();
		Producer p = new Producer(r);
		Consumer c = new Consumer(r);

	}

}
