package com.java8features;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Employee{
	int eid;
	String ename;
	double salary;
	public Employee(int eid, String ename, double salary) {
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}
}

public class TestJ8PFCExample {
	public static void main(String[] args) {
		//Employee e1=new Employee(101,"Umesh",250000);
//		Employee e2=new Employee(102,"Suresh",350000);
//		Employee e3=new Employee(103,"Ramesh",600000);
//		Employee e4=new Employee(104,"khalmesh",450000);
//		Employee e5=new Employee(105,"Jagadesh",750000);
		 List<Employee> Elist=new ArrayList<>();
		 Elist.add(new Employee(101,"Umesh",250000));
		 Elist.add(new Employee(102,"Suresh",350000));
		 Elist.add(new Employee(103,"Ramesh",600000));
		 Elist.add(new Employee(104,"khalmesh",450000));
		 Elist.add(new Employee(105,"Jagadesh",750000));
		Function<Employee,String> f1=(e)->{
			double salary = e.salary;
			String desgination="";
			if(salary>800000 && salary<0) {desgination="no Dest.";}
			else if(salary<=100000){desgination="System Assisant";}
			else if(salary<=200000){desgination="Software Engineer";}
			else if(salary<=300000) {desgination="System Engineer";}
			else if(salary<=400000) {desgination="Snr Software Engineer";}
			else if(salary<=500000) {desgination="Associate Software Engineer";}
			else if(salary<=600000){desgination="Software Developer";}
			else if(salary<=700000){desgination="Java Developer";}
			else if(salary<=800000){desgination="Java full stack Developer";}
			return desgination;
		};		
		Predicate<Employee> p1=(e)->e.salary>=500000.0;
		Consumer<Employee> c1=(em)->{
		if(p1.test(em)) {
		System.out.println(em.ename);
		System.out.println(em.salary);
		System.out.println(f1.apply(em));
		System.out.println("--------------------------------------");}};
		for(Employee emp:Elist) {
			c1.accept(emp);
		}
	}
}
