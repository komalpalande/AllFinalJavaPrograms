package ArrayList1;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<String> stud=new LinkedList();
		stud.add("Ram");
		stud.add("Sita");
		stud.add("Sitaram");
		System.out.println("Element at index 0 is "+stud.get(0));
		stud.set(2, "sona");
		
		for(String s:stud) {
			System.out.println(s);
		}
		LinkedList<String> cource=new LinkedList();
		cource.add("Java");
		cource.add("python");
		cource.add("farma");
		stud.addAll(cource);
		System.out.println(stud);
		

	}

}
