package com.sathvik;
class Person
{
	String name;
	int Age;
	String gender;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
}
class NewDemo
{
	
}
public class ClassDemo {

	public static void main(String[] args) {
		Person ramu= new Person();
		ramu.setName("Anushka");
		ramu.setAge(25);
		ramu.setGender("feamle");

		System.out.println("name of the person"+ramu.getName());
		System.out.println("name of the person"+ramu.getName());
		System.out.println("name of the person"+ramu.getName());
		
	}
		
		

}




