package QUEUE;

import java.util.ArrayDeque;

public class DeQueueDemo {

	public static void main(String[] args) {
		ArrayDeque p1= new ArrayDeque();
		p1.add("Abc");
		p1.offer("Abc");
		p1.add(12);
		p1.offer(20);
		p1.addFirst(10);
		p1.addLast(11);
		p1.offerFirst(13);
		p1.offerLast(14);
		
		
//		p1.add(null);//null is not allowed
		System.out.println(p1);
//		p1.clear();
		System.out.println(p1.peekFirst());//13
		System.out.println(p1.peekLast());//14
		System.out.println(p1.peek());//13

		
		
		System.out.println(p1.element());//13
		
		
		
		System.out.println(p1.removeFirst());//13
		System.out.println(p1);//[10, Abc, Abc, 12, 20, 11, 14]
		System.out.println(p1.removeLast());//14
		System.out.println(p1);
		System.out.println(p1.remove());
		System.out.println(p1);
		
		
		System.out.println(p1.poll());
		System.out.println(p1.pollFirst());
		System.out.println(p1.pollLast());
		
		
		
		
		System.out.println();
		

	}

}
