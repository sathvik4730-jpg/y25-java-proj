package com.sathvik;
import java.util.Scanner;
public class addition {
	public static void main(String[] args) 
	{
		int r1,c1,r2,c2;
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter rows of an first array:");
		r1=s1.nextInt();
		System.out.println("Enter columns of an first array");
		c1=s1.nextInt();
		int a[][]=new int[r1][c1];
		System.out.println("Enter First Array elements are:");
		for(int i=0;i<r1;i++)
		{
			for(int j=0;j<c1;j++)
			{
				System.out.println("enter a["+i+"]["+j+"] element:");
				a[i][j]=s1.nextInt();
			}
		}
		System.out.println("First Array Elements are:");
		for(int i=0;i<r1;i++)
		{
			for(int j=0;j<c1;j++)
			{
				System.out.print(a[i][j]+"\t");
			}
		System.out.println();
		}
		System.out.println("Enter rows of an second Array:");
		r2=s1.nextInt();
		System.out.println("Enter columns of an second Array:");
		c2=s1.nextInt();
		int b[][]=new int[r2][c2];
		System.out.println("Enter Second Array elements are:");
		for(int i=0;i<r2;i++)
		{
			for(int j=0;j<c2;j++)
			{
				System.out.println("enter b["+i+"]["+j+"]element:");
				b[i][j]=s1.nextInt();
			}
		}
		System.out.println("Second Array Elements are:");
		
		for(int i=0;i<r2;i++)
		{
			for(int j=0;j<c2;j++)
			{
				System.out.print(b[i][j]+"\t");
			}
			System.out.println();
		}
		int c[][]=new int[r1][c2];
				{
					for(int i=0;i<r1;i++)
					{
						for(int j=0;j<c2;j++)
						{
								c[i][j]+=a[i][j]+b[i][j];
						}
					}
					System.out.println("Result matrix elements are:");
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
