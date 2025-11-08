package QUEUE;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		PriorityQueue <Integer>p1=new PriorityQueue<Integer>();
		p1.add(6);
		p1.add(5);
		p1.add(4);
		p1.add(3);
		p1.add(2);
		p1.add(1);
		System.out.println(p1);
//		           1
//		          / \
//		         3   2
//              / \  /
//             6   4 5
//	Output:- [1, 3, 2, 6, 4, 5]
	}

}
