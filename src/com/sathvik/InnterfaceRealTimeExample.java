package com.sathvik;
interface  DataBase{
	//only abstract methods
	
	
	void connect();
	void dissconnect();
}
class Oracle implements DataBase{

	@Override
	public void connect() {
		
		System.out.println("i want to connesc tto oracle");
		
	}

	@Override
	public void dissconnect() {
		System.out.println("i want to disconnesc tto oracle");
		
	}
	
}
class Mysql implements DataBase{

	@Override
	public void connect() {
		// TODO Auto-generated method stub
		System.out.println("i want to connesc tto sql");
	}

	@Override
	public void dissconnect() {
		// TODO Auto-generated method stub
		System.out.println("i want to connesc tto sql");
	}
	
}
public class InnterfaceRealTimeExample {
	public static void main(String[] args) {
		Oracle s1=new Oracle();
		s1.connect();
		s1.dissconnect();
		Mysql s2=new Mysql();
		s2.connect();
		s2.dissconnect();
}

}
