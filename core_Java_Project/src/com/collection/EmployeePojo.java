package com.collection;

public class EmployeePojo {
	private int eid;
	private String ename;
	private  String job;
	private  String emgr;
	private  double esal;
	 EmployeePojo(int eid,String ename,String job,String emgr,double esal){
		 this.eid=eid;
		 this.ename=ename;
		 this.job=job;
		 this.emgr=emgr;
		 this.esal=esal;
	 }
	 public String toString() {
	 return "eid" + "ename" + "job" + "emgr" + "esal";}
}
