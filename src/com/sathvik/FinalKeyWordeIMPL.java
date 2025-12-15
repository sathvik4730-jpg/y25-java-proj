package com.sathvik;
class A{
	final void dispaly(){
		System.out.println("it is final method");
	}
}
class B extends A{
	void display2() {
		System.out.println("it is non final method");
	}
}
public class FinalKeyWordeIMPL {

	public static void main(String[] args) {
		B b1=new B();
		b1.dispaly();
		b1.display2();
		

	}

}
