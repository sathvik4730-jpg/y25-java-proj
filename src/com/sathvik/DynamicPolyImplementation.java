package com.sathvik;
class calculate{
	void calculate(int x) {
		System.out.println("square of x"+(x*x));
	}
}
class calculate2 extends calculate{
	void calculate(int x) {
		System.out.println("square root"+Math.sqrt(x));
	}
	
}
public class DynamicPolyImplementation {

	public static void main(String[] args) {
		calculate2 obj1=new calculate2();
		obj1.calculate(25);//superclassmethodbythe sub class
		

	}

}
