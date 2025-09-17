package com.queueexample;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueEx {

	public static void main(String[] args) {
		PriorityQueue<Integer> pq=new PriorityQueue<Integer>();
		pq.offer(12);
		pq.offer(20);
		pq.offer(30);
		pq.offer(27);
		
		Iterator itr=pq.iterator();
		while(itr.hasNext())
		{
			Integer i=(Integer)itr.next();
			System.out.println(i);
		}
		
		System.out.println("Peek no:"+pq.peek()); //shows the top most element
		System.out.println("Poll :"+pq.poll()); //removes the top most element
		System.out.println(pq);
		System.out.println(pq.re);
		
	}

}
