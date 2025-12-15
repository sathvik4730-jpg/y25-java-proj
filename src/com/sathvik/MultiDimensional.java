package com.sathvik;

public class MultiDimensional {

	public static void main(String[] args) {
		int a[][]= {{10,20,30},{40,50,60},{70,80,90}};
		
		for(int i=0;i<3;i++)
		{
		for(int j=0;j<3;j++)
		{
			System.out.print(a[i][j]+"\t");
		}
		System.out.println();
		}
		int[][]b=new int[][]{{10,20,30},{40,50,60},{70,80,90}};
		for(int i=0;i<3;i++)
		{
		for(int j=0;j<3;j++)
		{
			System.out.print(b[i][j]+"\t");
		}
		System.out.println();
		}
		int c[][]=new int[3][2];
		c[0][0]=5;
		c[0][1]=6;
		c[1][0]=5;
		c[1][1]=6; 
		c[2][0]=5;
		c[2][1]=6;
		for(int i=0;i<3;i++)
		{
		for(int j=0;j<2;j++)
		{
			System.out.print(c[i][j]+"\t");
		}
		System.out.println();
		}
		
		
	}

}