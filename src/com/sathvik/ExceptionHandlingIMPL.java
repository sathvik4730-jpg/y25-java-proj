package com.sathvik;

public class ExceptionHandlingIMPL {
	public static void main(String[] args) {
		int a=10,b;
		System.out.println("open file");
		System.out.println("a="+a);
		try
		{
			
		
		//exception occurred;
		b=a/2;
		System.out.println("b="+b);
		int s[]=  new int  []{10,20,30};
		s[5]=100;
		System.out.println(s[5]);
		
		}
		catch (ArithmeticException ae) {
			System.out.println(ae);
			System.out.println("divide number by zero is invalid");
			
		}
		catch (ArrayIndexOutOfBoundsException  aie) {
			System.out.println(aie);
		}
		finally {
			System.out.println("close file");
		}
		
		

	}

}
