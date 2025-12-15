package com.sathvik;
class Teacher
{
	int id;
	String name;
	double salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
	
}
class Student extends Teacher
{
	
	double marks;
	
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	
}
public class inheritancerequirement {
	public static void main(String[] args) {
		/*Teacher t1=new Teacher();
		t1.setId(1234);
		t1.setName("thamana");
		t1.setSalary(1000.2344);
		System.out.println("id="+t1.getId());
		System.out.println("id="+t1.getName());
		System.out.println("id="+t1.getSalary());*/
		Student s1=new Student();
		s1.setId(1256);
		s1.setName("ntr");
		s1.setSalary(100.56);
		s1.setMarks(234.89);
		System.out.println("id="+s1.getId());
		System.out.println("name="+s1.getName());
		System.out.println("sal="+s1.getSalary());
		System.out.println("marks="+s1.getMarks());
		

	}

}
