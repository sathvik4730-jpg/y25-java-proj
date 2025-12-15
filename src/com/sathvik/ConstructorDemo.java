package com.sathvik;
class Employee
{
	String name="virat kohli";
	int age=3245678;
	double salary=83847487;
	//creation of constructor
	//default constructor
	Employee() 
	{
		//initialize the instance variable
		System.out.println("it is default constructor");
		System.out.println("name is"+name);
		System.out.println("age3 is"+age);
		System.out.println("salis"+salary);
	}
	Employee(String name,int age,double salary){
		
		//left side instance variable//right side parameter
		this.name=name;
		this.age=age;
		this.salary=salary;
		System.out.println("name is"+this.name);
		System.out.println("age3 is"+this.age);
		System.out.println("salis"+this.salary);
		this.display();
		
		
	}
	void display()
	{
		System.out.println("name is"+this.name);
		System.out.println("age3 is"+this.age);
		System.out.println("salis"+this.salary);
		
	}
	
}
public class ConstructorDemo {

	public static void main(String[] args) {
		Employee e1= new Employee();
		//e1.display();//
		Employee e2=new Employee("balaya",62,10000.56);
		//e2.display();
		//Employee e3=new Employee();
		//e3.display();//
		
	}

}
