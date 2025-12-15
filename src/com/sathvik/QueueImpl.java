package com.sathvik;

import java.util.PriorityQueue;

public class QueueImpl {

	public static void main(String[] args) {
		PriorityQueue<Integer>s3=new PriorityQueue<Integer>();
		s3.add(10);
		s3.add(20);
		s3.add(100);
		s3.add(30);
		s3.add(1000);
		System.out.println("elementsare"+s3);//allow the duplicate
		System.out.println(s3.peek());
		s3.poll();//remove the first element 
		System.out.println("elementsafter pollare"+s3);
		System.out.println("size of object"+s3.size());
		s3.remove();
		System.out.println("elements after remove"+s3);
	}

}