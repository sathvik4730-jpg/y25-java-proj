package com.sathvik;

import java.util.HashMap;
import java.util.Map;

public class HashMapimpl 
{
	public static void main(String[] args) {
		HashMap<Integer, Integer>hm=new HashMap<Integer, Integer>();
		hm.put(1, 50);
		hm.put(2, 500);
		hm.put(3, 505);
		hm.put(4, 600);
		hm.put(7, 506);
		hm.put(9, 50);//repersents on BASED on key//hash map will represent dat IN SET format 
		System.out.println("map elements are"+hm);
	System.out.println("get kaysfrom map object"+hm.keySet());//to retrive key7s from map object we use key set method //list format
	
	System.out.println("get values from map object"+hm.values());//to retrive on;ly values from map object we use values//list order
	//retrive elements from map object 
	System.out.println("hash map elemnts are");
	for(Map.Entry<Integer, Integer> m:hm.entrySet()) {
		System.out.println(m.getKey()+"\t"+m.getValue());
	}


}

}
