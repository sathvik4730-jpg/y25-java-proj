package com.sathvik;

public class MethodArrayDemo {
	int a[]= {10,20,30,40,50};
 static void display(int a[])
{
	 System.out.println("arrayelmentsare");
for(int i=0;i<5;i++)	
{
	System.out.println(a[i]);
}
}
	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		MethodArrayDemo.display(a);
	}

}