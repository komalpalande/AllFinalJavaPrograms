package QUEUE;

import java.util.PriorityQueue;

public class QueueMethods {

	public static void main(String[] args) {
		PriorityQueue<Integer> p1=new PriorityQueue<Integer>();
		p1.add(12);
		p1.add(35);
		p1.add(90);
		p1.add(67);
		p1.offer(50);//offer(): it is it's own method 
//		System.out.println(p1);
//		System.out.println(p1.isEmpty());
//		System.out.println(p1.size());
//		System.out.println(p1.contains(90));
//		p1.remove(12);
//		System.out.println(p1);
//		p1.clear();
//		System.out.println(p1);
//		System.out.println(p1.isEmpty());
		
		
		
		
		
//		ALL MERHODS OF PRIORITY QUEUE
		
		//use to check the top of the element
//		System.out.println(p1.peek());
		
		
		//use to check top of the queue and remove the next step
//		p1.poll();
//		System.out.println(p1);
		
		
//		p1.clear();
//		System.out.println(p1.peek());//returns null
//		System.out.println(p1.element());//return exception
		
		
		
//		p1.clear();
//		System.out.println(p1.poll());//return null
//		System.out.println(p1);
	    // both works same but one return null and anther return exception
//		p1.remove();
//		System.out.println(p1);return excpetion
		
		
	}

}
