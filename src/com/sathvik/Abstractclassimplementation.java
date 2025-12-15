package com.sathvik;
abstract class Area{
	String name;
	Area(String name)
	{
		this.name=name;
	}
	//display method implemented (because of body we have written)is called concrete method
	void dispaly() {
		System.out.println("i am implamenting abstract classes");
		System.out.println("iam:"+this.name);
	
	}
	//not implemented no body is called as abstract method
	abstract void area();
}
//creation of sub class
class rectangle extends Area
{
	rectangle(String name)
	{
		super(name);
	}

	@Override
	void area() {
		int l=10;
		int b=20;
		System.out.println("area of rectangle"+(l*b));
		
	}
	void display2()
	{
		System.out.println("it is its own diaplay2 ");
	}
	
}
class triangle extends Area
{

	triangle(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}

	@Override
	void area() {
		int base=10;
		int height=20;
		System.out.println("area of triangle"+(0.5*base*height));
		
	}
	
}
public class Abstractclassimplementation 
{
	public static void main(String[] args) {
		  //create reference variable
		Area obj;
		rectangle obj1=new rectangle("ramu");
		obj=obj1;
		obj.dispaly();
		obj.area();
		obj1.display2();
		triangle o2=new triangle("paandu");
		obj=o2;
		obj.dispaly();
		obj.area();//when the different objects can bee done different work
		
	}
	
	}


