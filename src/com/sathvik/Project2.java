package com.sathvik;
import java.util.Scanner;

public class Project2 {

	public static void main(String[] args) {
		int r1,c1,r2,c2;
		Scanner s1= new Scanner(System.in);
		System.out.println("enter no of rows in first array:");
		r1=s1.nextInt();
		System.out.println("enter no of coloumns in first array:");
		c1=s1.nextInt();
		int a[][]= new int [r1][c1];
		System.out.println("enter First array elements are");
		for(int i=0;i<r1;i++)
		{
			for(int j=0;j<c1;j++)
			{
					System.out.println("enter a["+i+"]["+j+"]element:");
					a[i][j]=s1.nextInt();
			}
		}
System.out.println("First arry elements are:");
for(int i=0;i<r1;i++)
{
	for(int j=0;j<c1;j++)
	{
			System.out.println(a[i][j]+"\t");
	}
	System.out.println();
}
System.out.println("enter no of rows in second array:");
r2=s1.nextInt();
System.out.println("enter no of coloumns in second array:");
c2=s1.nextInt();
int b[][]= new int [r2][c2];
System.out.println("enter second array elements are");
for(int i=0;i<r1;i++)
{
	for(int j=0;j<c1;j++)
	{
			System.out.println("enter b["+i+"]["+j+"]element:");
			b[i][j]=s1.nextInt();
	}
}
System.out.println("second arry elements are:");
for(int i=0;i<r1;i++)
{
for(int j=0;j<c1;j++)
{
	System.out.println(a[i][j]+"\t");
}
System.out.println();

	}
if(c1!=r2)
{
	System.out.println("matrix multiplication is not [possible");
	System.exit(0);
	
}
else
{
	int c[][]=new int[r1][c2];
	for(int i=0;i<r1;i++)
		
	{
		//gives first all elements
		for(int j=0;j<c2;j++)
		{
			//gives first row and first coloumn element c[0][0]
			c[i][j]=0;
			for(int k=0;k<r2;k++)
			{
				c[i][j]+=a[i][k]*b[k][j];
			}
		}
	}

		System.out.println("Result Matrix elements are:");
		for(int i=0;i<r1;i++)
		{
			for(int j=0;j<c2;j++)
			{
				System.out.print(c[i][j]+"\t");
			}
			System.out.println();

	}
}
}
}