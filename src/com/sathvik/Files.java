package com.sathvik;
import  java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
public class Files {

	public static void main(String[] args) throws IOException {
		
		
		DataInputStream dis=new DataInputStream(System.in);
		System.out.println("Enter data from key board to write into file");
		char ch;
		//write data into file
		try
		{
			FileOutputStream fos=new FileOutputStream("chintu.txt",true);
			BufferedOutputStream bos=new BufferedOutputStream(fos);
		while((ch=(char)dis.read())!='@')
		{
			fos.write(ch);
		}
		//fos.close();
		//bos.close();
		}
		catch (Exception e) 
		{
			// TODO: handle exception
		}
		
		finally
		{
			System.out.println("file created with content");
		}
		dis.close();
		//Read data from file
		System.out.println("File content is:");
		try
		{
			FileInputStream fis=new FileInputStream("chintu.txt");
			//fis--> file pointer
			int ch1;
			 while((ch1=fis.read())!=-1)
			 {
			System.out.print((char) ch1);
			 }
			 System.out.println();
			 fis.close();
		}
		catch (Exception e) 
		{
			// TODO: handle exception
		}
		finally 
		{
			System.out.println("File Reading Completed");
		}
	}
		

	}

}
