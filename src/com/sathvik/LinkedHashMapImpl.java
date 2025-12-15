package com.sathvik;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapImpl {

	public static void main(String[] args) {
	LinkedHashMap<Integer, String> lm=new LinkedHashMap<Integer, String>();
	lm.put(10, "virat");
	lm.put(1, "virat1");
	lm.put(2, "virat2");
	lm.put(4, "virat3");
	lm.put(6, "virat4");
	lm.put(7, "virat5");
	System.out.println("elemnts re"+lm);
	lm.remove(3);
	
	System.out.println("elements before"+lm);
	//retrive elemnts using earlier procedure//
	for(Map.Entry<Integer,String> m:lm.entrySet()) {
		System.out.println(m.getKey()+"\t"+m.getValue() );
	}
	

	}

}