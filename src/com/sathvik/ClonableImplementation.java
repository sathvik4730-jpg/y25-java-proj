package com.sathvik;
class Emp1{//then it is createad as the implementation class from clonable interface
			void dispaly() {
				System.out.println("cloninng of object creation");
			}
			  Object myClone()  throws CloneNotSupportedException {
				return super.clone();
			}
		}
public class ClonableImplementation {

	public static void main(String[] args) throws CloneNotSupportedException {
			Emp1 e1=new Emp1();
			e1.dispaly();
			//clonable object for Emp1 class
			Emp1 e2=(Emp1)e1.myClone();
			e2.dispaly();
			
		}

	}


