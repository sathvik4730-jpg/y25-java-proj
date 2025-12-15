package com.sathvik;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayListImplementation {

	public static void main(String[] args) throws Exception 
	{
		ArrayList<Double> al=new ArrayList<Double>();
		System.out.println("employee salries are ");
		//add //duplictes are available
		al.add(10.56);
		
		al.addFirst(56.89);
		al.addLast(100.56);
		al.add(103.56);
		al.add(104.56);
		al.add(105.56);
		al.add(3,20.56);
		al.add(null);
		System.out.println(al.contains(10.56));
		Iterator<Double>s=al.iterator();
		System.out.println("objects elemnts are");
		while(s.hasNext()) {
			System.out.println(s.next());
		}
		
		System.out.println("element available at position"+"\t"+al.indexOf(10.56));
		//in list index can be start from 0 th position
		System.out.println("element available at position"+"\t"+al.lastIndexOf(10.56));
		System.out.println("size"+al.size());
		al.set(3, 7.89);
		System.out.println("get elemnt"+al.get(2));
		System.out.println("get object elemnt"+al.get(3));
		System.out.println("get object elemnt"+al.getFirst());
		System.out.println("get object elemnt"+al.getLast());
		al.remove(2);
		System.out.println("objects elements after remove operation");
		Iterator<Double>t=al.iterator();
		while(t.hasNext()) {
			System.out.println(t.next());//unorder elements
		}
		

	}

}
