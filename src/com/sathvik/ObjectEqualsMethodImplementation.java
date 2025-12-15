package com.sathvik;
 class Emp5{
	 void dispaly() {
		 System.out.println("Object Equals method");
	 }
 }
public class ObjectEqualsMethodImplementation {

	public static void main(String[] args) {
		
		Emp5 e1=new Emp5();
		//we are comparing the address so it is called not equals 
		
		Emp5 e2=new Emp5();
	Integer i1=new Integer(10);
	Integer i2=new Integer(20);
	System.out.println(e1.hashCode());
	System.out.println(e2.hashCode());
	if(e1.equals(e2)) {
		System.out.println("two objects are equal");
	}
	else {
		System.out.println("two objescts are not eqaul");
	}
	if(i1.equals(i2)) {
		System.out.println("two wrapperobjects are equal");
	}
	else {
		System.out.println("two wrapperobjescts are not eqaul");
	}

	}

}
