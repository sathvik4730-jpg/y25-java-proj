package com.sathvik;

import java.util.Scanner;

public class CharClassDemo {
	public static void main(String[] args) {
		System.out.println("enter any character");
		Scanner s1=new Scanner(System.in);
char ch=s1.next().charAt(0);
int a=97;//askey value of small a

System.out.println("entered characteris "+Character.isLetter(ch));
System.out.println("entered characteris "+Character.isDigit(ch));
System.out.println("entered characteris "+Character.isWhitespace(ch));
System.out.println("entered characteris "+Character.isLetterOrDigit(ch));
System.out.println("entered characteris "+Character.isLowerCase(ch));
System.out.println("entered characteris "+Character.isUpperCase(ch));
System.out.println("entered characteris "+Character.toLowerCase(ch));
System.out.println("entered characteris "+Character.toUpperCase(ch));
System.out.println("entered characteris "+Character.toUpperCase(a));
System.out.println("entered characteris "+Character.isSpaceChar(ch));

	}
	

}
