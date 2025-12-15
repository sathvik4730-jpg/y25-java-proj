package com.sathvik;
class Sample1
{
	void sum()
	{
		int a=10,b=20,result;
		result=a+b;
		System.out.println("result of addition="+result);
	}
	 int sub()
	{
		int a=20,b=30,result;
		result=a-b;
		return result;
	}
	int mul(int x,int y)
	 {
		 int a,b,result;
	  a=x;
	  b=y;
	  result=a*b;
	 return result;
	 }
}
public class Nonstatic { //the code must be savesd in main method

	public static void main(String[] args) {
		Sample1 s1=new Sample1();
		s1.sum();
		int result=s1.sub();
		System.out.println("subtraction result="+result);
		int result1=s1.mul(10, 20);
		System.out.println("multiplication result="+result1);
		
	}

}