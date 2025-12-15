package com.sathvik;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListImpl {

	public static void main(String[] args) {
		LinkedList<String>fr=new LinkedList<String>();
		fr.add("BANANNA");
	    fr.add("apple");
	    fr.add(null);
	    fr.add("orange");
	    fr.add("grapes");
	    fr.add("mango");
	    System.out.println("fruits names are");
	    //forward
	    Iterator<String>i1=fr.iterator();
	    while(i1.hasNext()) {
	    	System.out.println(i1.next());
	    }
	    //backward
	    System.out.println("object elements from last elemnt to first elemnt ");
	    
	   while(((ListIterator<String>) i1).hasPrevious() ){
		   System.out.println(((ListIterator<String>) i1).previous());
		   
	   }


	
	}

}