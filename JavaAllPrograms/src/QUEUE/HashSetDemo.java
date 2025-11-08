package QUEUE;

import java.util.HashSet;

public class HashSetDemo {

	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		HashSet<Integer> h1=new HashSet<Integer>();
		h1.add(100);
		h1.add(50);
		h1.add(1);
		HashSet<Integer> h2=new HashSet<Integer>();
		h2.add(1);
		h2.add(45);
		h2.add(89);
		
		System.out.println(h1);
		System.out.println(h2);
		h1.addAll(h2);//this is a deep copy 
		
		h2=(HashSet<Integer>)h1.clone();
		System.out.println(h2);
		//this is live copy this is not deep copy this id shallow copy
//		
//		
		System.out.println(h1);
		h1.removeAll(h2);
		
		System.out.println(h1);
		System.out.println(h2);
		h2.remove(1);
		
		System.out.println(h2);
		System.out.println(h2.contains(89));
		
		
		h1.retainAll(h2);// it returns all the common data
		System.out.println(h1);
		
	}

}
