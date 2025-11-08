package QUEUE;

import java.util.Stack;

public class StackDemo2 {

	public static void main(String[] args) {
		Stack<Double> marks=new Stack<Double>();
		marks.push(90.2);
		marks.push(91.2);
		marks.push(92.2);
		marks.push(93.2);
		marks.push(94.2);
		//90.2 91.2 92.2 93.2 94.2
		for(Double s: marks) {
			System.out.print(s+" ");
		}
		System.out.println(marks);
		
		System.out.println("peek() "+marks.peek());
		System.out.println(" search() "+marks.search(90.2));
		
		marks.pop();
		System.out.println(marks);
		
		marks.clear();//this is not a stack's method stack has its method
//		called as pop but it clear is method of collection thais why it used
		System.out.println(marks.empty());
		
	}

}
