package com.collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
//set object as class name
class Student{
	int id ;String name;
	Student(int id ,String name){
		this.id=id;
		this.name=name;
	}
	@Override
	public String toString() {
		return "Student[ sid: "+id+" sname: "+name+" ]";
	}
	//Override equals
	@Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // same reference
        if (obj == null || getClass() != obj.getClass()) return false;

        Student s = (Student) obj;
        return id == s.id && Objects.equals(name, s.name);
    }

    // Override hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class TestSetDemo4 {
	
public static void main(String args[]) {
	Set<Student> ss = new HashSet<>();
	//its duplicates values using object type data type...
	//to avoid these of data by overide hashcode and equals
	Student s1=new Student(1,"yash");
	Student s2=new Student(1,"yash");
	ss.add(s1);
	ss.add(s2);
    System.out.println(ss.size());
    System.out.println(ss);
}
}
