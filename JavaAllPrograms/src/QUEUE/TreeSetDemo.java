package QUEUE;

import java.util.*;

public class TreeSetDemo {

	public static void main(String[] args) {
		TreeSet<Integer> ob= new TreeSet<Integer>();
		ob.add(1);
		ob.add(50);
		ob.add(24);
		ob.add(2);
//		ob.add(null)  //Does not allow the null
//		ob.add(1);   // does not allow the duplicate value
//		ob.add("abc");// does not allow the hetarogenous elements
		System.out.println(ob);// for the sorting order
		TreeSet<Integer> ob1= new TreeSet<Integer>();
		ob1.add(23);
		ob1.add(67);
		ob1.add(1);
		ob1.addAll(ob);
		System.out.println("AddAll: "+ob1);
		
		ob1.retainAll(ob);
		System.out.println("RetainAll : "+ob1);
		
		ob1.removeAll(ob);
		System.out.println("Remove All : "+ob1);
		
		System.out.println("Size "+ob.size());
		System.out.println("Size "+ob1.size());
		
		System.out.println("contains 1 "+ob.contains(1));
		System.out.println("Contains 5 "+ob.contains(5));
		
		System.out.println("isEmpty: "+ob1.isEmpty());
		
		ob1=(TreeSet<Integer>)ob.clone();	
		System.out.println("Clone "+ob1);
		
		
		ob1.remove(50);
		System.out.println("Remove "+ob1);
		
		
		ob.clear();
		System.out.println(ob);
		
		
//		ceiling(); = it returns the greater than equals to data if find 
//		equals data then return it but not find equal then it return greater 
//		than data that is nearest.
		System.out.println("Ceiling: "+ob1.ceiling(10));//ele<= greater than equals to
		
		
		//it return near greater than given element not equals to
		System.out.println("Higher: "+ob1.higher(1));//ele< greater than
		
		
		System.out.println("floor: "+ob1.floor(24));//ele>= less than equals to
		
		System.out.println("lower: "+ob1.lower(24));//ele> less than 
		
		
		
		
		
		
		

	}

}
