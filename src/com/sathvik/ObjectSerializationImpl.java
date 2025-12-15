package com.sathvik;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Teacher2 implements Serializable// it must import from the seriabilizable io
{
	
	private static final long serialVersionUID = 1L;
	int tid;
	String tname;
double tsalary;
public Teacher2(int tid, String tname, double tsalary) {
	super();
	this.tid = tid;
	this.tname = tname;
	this.tsalary = tsalary;
}
void display() {
	System.out.println(this.tid+"\t"+this.tname+"\t"+this.tsalary+"\t");
}
}
public class ObjectSerializationImpl {

	public static void main(String[] args)
	{
		Teacher2 t1=new Teacher2(1234,"anushka",100.56);
		try {
		//write an object into the file is called as object serialization//
		FileOutputStream  fos=new FileOutputStream("chintu.txt");//license file to write the object
		ObjectOutputStream oos= new ObjectOutputStream (fos);
		oos.writeObject(t1);
		fos.close();
		oos.close();
		}
		catch (Exception e){
			System.out.println(e);
			
		}
		finally {
			System.out.println("object stored into file ");
		}
		//desrialization --read an object
		System.out.println("read an object from file ");
		try {
			FileInputStream fis =new FileInputStream("chintu.txt");
			ObjectInputStream ois=new ObjectInputStream (fis);
			 Teacher2 bala=(Teacher2)ois.readObject();
			 bala.display();
			 fis.close();
			 ois.close();
		}
		catch (Exception e){
			System.out.println(e);
			
		}
		finally {
			System.out.println("desirialization stored into file ");
		}
		
	}

}