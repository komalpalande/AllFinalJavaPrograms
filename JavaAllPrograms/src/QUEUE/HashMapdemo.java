package QUEUE;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashMapdemo {

	public static void main(String[] a) {
		HashMap<Integer,String> student =new HashMap<Integer,String>();
		student.put(101, "sneha");
		student.put(102, "Priyanka");
		student.put(103, "Mahesh");
		student.put(104, "Anand");
		student.put(99, null);
		student.put(null, null);
		student.put(null, "Anand");
		
		
		System.out.println("map View"+student);
		
//		entrySet()=Return set view of all entries
		System.out.println("Set View "+ student.entrySet());
		
		
//		keySet()= returns all keys in set view
		System.out.println(student.keySet());
		
		
//		values()= return all values in set view
		System.out.println(student.values());
		
		
		for(Entry<Integer,String> e:student.entrySet()) {
			System.out.println(e.getKey()+"->"+e.getValue());
//			getKey()= return only key from the entry
//			getValue= returns only value from entry
//			
		
		}
		
		
		
		
////		//size()= return number of entries present in the object
////		and return type is int .
//		System.out.println(student.size());
//		
////		//containsKey()= check perticuler key is present or not in
////		the object and return boolean value
//        System.out.println(student.containsKey(104));
//        
////     //containsvalue()= check perticuler value is present or not in
////		the object and return boolean value
//        System.out.println(student.containsValue("Mahesh"));
//        
//        
////        get()= return value of particular key
//        System.out.println(student.get(101));
//        
//        
////        replace()= used to replace or change value of perticular key
//        student.replace(102, "Komal");
//        System.out.println(student);
//        
////        remove()= used to delete entry from the map/object
//        student.remove(104);
//        System.out.println(student);
        
//        
        
	}

}
