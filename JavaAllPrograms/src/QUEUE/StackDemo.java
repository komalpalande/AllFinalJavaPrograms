package QUEUE;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> s= new Stack<String>();
		s.push("AB");
		s.push("XY");
		s.push("EF");//add
		System.out.println(s);
		
		s.pop();
		System.out.println(s);
		
		
		System.out.println("Out put of peek method "+s.peek());
		
		System.out.println("Result of Search() "+s.search("EF"));
		System.out.println("Result of Search() "+s.search("AB"));
		
		System.out.println(s.search("AB"));
		
		System.out.println("Output of empty(): "+s.empty());
		s.pop();
		s.pop();//delete
		System.out.println("Output of empty(): "+s.empty());
		
		s.push(null);
		System.out.println(s);
		
		

	}

}
