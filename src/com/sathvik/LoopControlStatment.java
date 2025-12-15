package com.sathvik;
import java.util.Scanner;
public class LoopCsontrolStatment {

	public static void main(String[] args) 
	{
		int i;
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter i value");
		i=s1.nextInt();
		/*while(i<10)
		{
			System.out.println("sreeleeal");
			i++;
		}*/
		/*do
		{
			System.out.println("Samantha");
			i++;//i=+1
		}while(i<10);*/
		
		for(i=1;i<=2;i++)
		{
			System.out.println("samantaha");
			i++;
		}
		
		System.out.println("end of the loop");
	}
		

}