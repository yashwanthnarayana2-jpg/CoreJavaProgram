package com.collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

//Comparable
class Mobile implements Comparable<Mobile> {
    private int mid;
    private String Model;
    private String year;
    private double sal;
	 Mobile(int mid,String Model,String year,double sal){
		 this.mid=mid;
		 this.Model=Model;
		 this.year=year;
		 this.sal=sal;
	 }
	 @Override
	public int compareTo(Mobile o) {
//	  if(this.sal<o.sal) return 1;
//	  else if(this.sal>o.sal) return -1;
	  return (int) (this.sal-o.sal);
	}
	 @Override
	 public String toString() {
		return "Mobile [mid:" + mid + " Model:" + Model + ""
				+ " year:" + year + " sal:" + sal +"]";
	 }
	 
//	 public String toString() {
//		 return "mid:"+mid+"Model:"+Model+"year:"+year+"sal:"+sal;
//	 }
//	
}
public class TestComparable {

	public static void main(String[] args) {
		 Mobile m1=new Mobile(1011,"Redmi","2019",30000);
		 Mobile m2=new Mobile(1019,"vivo","2018",15000);
		 Mobile m3=new Mobile(101,"TaTaIndicom","2011",5000);
		 Mobile m4=new Mobile(1017,"O PPO","2017",40000);
		 Mobile m5=new Mobile(119,"Nokia","2012",1000);
		 //Coolection.sort applicable for List 
		List<Mobile> s= new LinkedList<>();
		s.add(m1);
		s.add(m2);
		s.add(m3);
		s.add(m4);
		s.add(m5);
		Collections.sort(s);
		for(Mobile m:s) {
			System.out.println(m);
		}

	}
}

