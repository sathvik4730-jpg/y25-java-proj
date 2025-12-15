package com.sathvik;
import java.util.Scanner;
public class Arrays {

	public static void main(String[] args) {
		int a[] = {10,20,30,40,50};
		int n;
		System.out.println("Array Elements ARE:");
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		System.out.println(a[3]); 
		System.out.println(a[4]);
		System.out.println("ARRAY Elements With LOOp");
		for(int i=0;i<a.length;i++)
		{
			//if(i==3)
			{
				//System.exit(0);
				//continue;
				//break;
			}//
			System.out.println(a[i]);
		}
		System.out.println("anothermethod");
		int[]b =new int[] {100,200,300,400,500};
		//acess array elements
		for(int i=0;i<b.length;i++)
		{
			System.out.println(b[i]);
			
		}
		//ANOYHER WAY
		System.out.println("3rd method");
		int c[]=new int[5];
		c[0]=5;
		c[1]=15;
		System.out.println("array value with default value");
		for(int i=0;i<c.length;i++)
		{
			System.out.println(c[i]);
			
		}
		//accesing of array elements using for each loop
		System.out.println("accesing of array elements using for each loop");
		for(int x:a)//x is the traversy element it will pointto the a:array
		{
			System.out.println(x);
		}
		//read an array elemants from keyboard
		System.out.println("enter no of size of an array ");
		Scanner s1=new Scanner(System.in);
		n=s1.nextInt();
		System.out.println(" enter array elements are");
		for(int i=0;i<n;i++)
		{
		System.out.println("enter"+"\t"+(i+1)+"\t" +"element");
		
		a[i]=s1.nextInt();
		}
		System.out.println("array elements are");
		for(int i=0;i<n;i++)
		{
			System.out.println(a[i]);
		}
		System.out.println(a[0]);
System.out.println("end of the loop");
		

	}

}
