package com.alltasks;
class Tickets {
	int totalTickets = 10;

	public synchronized void bookingTickets(int request) {
		if (request <= totalTickets) {
			totalTickets = totalTickets - request;
			System.out.println("Successfully Booked Tickets");
			System.out.println("Ticket booked:" + request);
			System.out.println("Available Tickets:" + totalTickets);
		} else {
			System.out.println("SORRY!!! Tickets are  not Available");
		}
	}
}

class UserThread1 extends Thread {
	Tickets t;
	int request;
	String username;

	UserThread1(Tickets t, int request, String username) {
      this.t=t;
      this.request=request;
      this.username=username;
	}
	public void run() {
		 
		t.bookingTickets(request);
		
		
	}
	

}

public class Taska48BookMyShow {

	public static void main(String[] args) {
		Tickets t=new Tickets();
        UserThread1 th=new UserThread1(t,5,"pavitra");
        UserThread1 th1=new UserThread1(t,5,"yashwanth");
        UserThread1 th2=new UserThread1(t,5,"praddep");
     th.start();
     th1.start();
     th2.start();
	}

}
