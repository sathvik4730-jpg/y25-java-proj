package com.sathvik;
import java.util.Scanner;
import java.util.Arrays;
public class Project3 {

	public static void main(String[] args) {
		/*Scanner s1= new Scanner(System.in);
		System.out.println(" enter no of elements we want");
		int n=s1.nextInt();
		int a[]=new int[n];
		System.out.println("entrer arry elements");
		for(int i=0;i<n;i++)
		{
			System.out.println("enter a["+i+"]+elements:");
			a[i]=s1.nextInt();
		}
System.out.println("array elemnts are:");
	
for(int i=0;i<n;i++)
{
	System.out.println(a[i]);
}
System.out.println(" array elements are storing in");
int temp;
/*if(a[0]>a[1])
	temp=a[1];
			a[0]=a[1];
					a[1]=temp;
for(int i=0;i<n-1;i++)
{
	//comparisions 
	for(int j=0;j<n-i-1;j++)
	{
					if(a[j]>a[j+1])
					{
						temp=a[j+1];
						
						    
								a[j+1]=a[j];
										a[j]=temp;
					}
}
	}
for(int i=0;i<n;i++)
{
	System.out.println(a[i]);
}
System.out.println("smallest elment in an array"+a[0]);
System.out.println("largest element in an array"+a[n-1]);
//searching
System.out.println("enter elemnt which we wnt to search");
 int se=s1.nextInt();
 boolean found=false;
 for(int i=0;i<n;i++)
 {
 if(se==a[i])
 {
	 System.out.println("elemnt"+"\t"+ se+"found at"+i+"\t"+" location");
	 found=true;
 break;
 }
 }
 if(found=false)
 
 {
	 System.out.println(se+"/t"+ "elemnt not found");
			s
	 System.exit(0);
 }*/
 //minand max when they are not in order
 int b[]= {20,10,40,30};
 int min=b[0];
 int max=b[0];
 for(int i=0;i<b.length;i++) {
 if(b[i]<min)
 {
	 min=b[i];
	 
 }
 if(b[i]>max)
 {
	 max=b[i];
 }
 }
System.out.println("smallest element in array= "+min);
System.out.println("largest element in array= "+max);
		 //print array elements in ascending order)
Arrays.sort(b);
for(int i=0;i<b.length;i++)
{
	System.out.println(b[i]);
}
}
}