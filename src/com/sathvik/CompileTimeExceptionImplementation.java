package com.sathvik;
import  java.io.DataInputStream;
import java.io.IOException;
public class CompileTimeExceptionImplementation {
	public static void main(String[] args)throws IOException  {
		DataInputStream DIS=new DataInputStream(System.in);
		System.out.println("enter ur name");
		String s2=DIS.readLine();
		System.out.println("entered name is"+s2);
	}

}
