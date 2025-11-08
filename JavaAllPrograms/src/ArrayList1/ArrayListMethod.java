package ArrayList1;
import java.util.ArrayList;

public class ArrayListMethod {

	public static void main(String[] args) {
		System.out.print("First list is : ");
		ArrayList<Integer> marks=new ArrayList();
		marks.add(90);
		marks.add(91);
		marks.add(78);
		marks.add(90);
		//add() := add one element in the list
		for(Integer i:marks) {
			System.out.print(i+" ");
		}
		System.out.println("Second list :");
		ArrayList<Integer> percentage=new ArrayList();
		percentage.add(45);
		percentage.add(35);
		System.out.println(percentage);
		
		marks.addAll(percentage);
		System.out.println(marks);
		
//		get(index)
		System.out.println("element at index 2 is: "+marks.get(2));
		
//		set(index,element)
		marks.set(4, 10);
		System.out.println("After using set() "+marks);
		
		
//		remove(index)
        marks.remove(2);
        System.out.println(marks);
        
        
//        remove(element) this not work on interger list
        ArrayList<Double>data=new ArrayList();
        data.add(10.10);
        data.add(15.1);
        data.add(20.90);
        System.out.println(data);
        data.remove(10.10);
        System.out.println(data);
        
        System.out.println(marks);
        
        marks.removeAll(percentage);
        System.out.println("After removing all "+marks);
        System.out.println("Size of list is: "+marks.size());
//        isEmpty()
        
        System.out.println("Is list is empty?? "+marks.isEmpty());
//        clear()
        marks.clear();
        
        System.out.println("Clear all element ");
        System.out.println("Is list is empty?? "+marks.isEmpty());
        

        System.out.println(percentage);
        percentage.add(145);
        percentage.add(45);
        percentage.add(90);
        System.out.println(percentage);
//      indexOf(Element)
        System.out.println("Index of first occurence of 45 is: "+percentage.indexOf(45));
        //LastIndex(elemnt)
        System.out.println("Index of last occurence of 45 is: "+percentage.lastIndexOf(45));  
        System.out.println();
      
        
        

        


        

	}

}
