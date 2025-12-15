package com.sathvik;
import java.util.Scanner;
public class Project1 {

	public static void main(String[] args)throws Exception
	
	{
		int a,b,result;
		char ch;
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter a value");
		a=s1.nextInt();
		System.out.println("Enter b value");
		b=s1.nextInt();
		System.out.println("Enter operator what we need:");
		ch=s1.next().charAt(0);
		switch(ch)
		{
		case '+':
		{
			result=a+b;
			System.out.println("Result of entered operator is="+result);
			break;
		}
		case '-':
		{
			result=a-b;
			System.out.println("Result of entered operator is="+result);
			break;
		}
		case '*':
		{
			result=a*b;
			System.out.println("Result of entered operator is="+result);
			break;
		}
		case '/':
		{
			result=a/b;
			System.out.println("Result of entered operator is="+result);
			break;
		}
		case '%':
		{
			result=a%b;
			System.out.println("Result of entered operator is="+result);
			break;
		}
		default:
		
			
			System.out.println("invalid");
			break;
		}
		System.out.println( "end of my project");
		}
		
				
		
		
		

	}