package com.sathvik;
class One{
	int i1=10;
	One()
	{
		System.out.println(" it is super class default constructor");
		System.out.println("super class variable value"+this.i1);
	}
	One(int i1)
	{
		this.i1=i1;
		
	}
	void display()
	{
		System.out.println("super class variable="+this.i1);
	}
}
class Two extends One
{
	int i2=100;
	Two(){
		super(200);
		System.out.println("it is sub calss default constructer");
		System.out.println("sub vlass variable"+this.i2);
		System.out.println("supervariable"+super.i1);
		super.display();
	}
	Two(int i2){
		
		super(200);
		this.i2=i2;
	}
	
	}
public class lnheritaanceconstructor {

	public static void main(String[] args) {
		Two t2=new Two();//while creating AN OBJECT in sub class if we are not passing any parameter then first super class default constructor will be worked
		

	}

}
