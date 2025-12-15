package com.sathvik;
class Garbage{
	void dispaly() {
		System.out.println("impla=ementation of garbage collector");
	}
	
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
		System.out.println("removed unraferenced object");
	}
}
public class GarbageCollectionImpl 
{
	public static void main(String[] args) 
	{
		Garbage g1=new Garbage();
		g1.dispaly();
		Garbage g2=new Garbage();
		g2=null;
		//call garbage collector 
		//static method 
		//available in systemclass 
		System.gc();
		g2.dispaly();
	}

}
