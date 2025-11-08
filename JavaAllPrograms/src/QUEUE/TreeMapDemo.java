package QUEUE;

import java.util.TreeMap;

public class TreeMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer,String> student=new TreeMap<Integer,String>();
        student.put(101, "Komal");
        student.put(90, "Priyanka");
        student.put(5, "Neha");
        student.put(143, "Sneha");
//        student.put(null, "Sneha");// null not store in key but
//                                 null store in value
        System.out.println("Map view = "+student);
        // output is in sorting order
        
	}

}
