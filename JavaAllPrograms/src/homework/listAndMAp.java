package homework;

import java.util.HashMap;
import java.util.LinkedList;

public class listAndMAp {

	public static void main(String[] args) {
		LinkedList<String> fruit=new LinkedList<>();
		fruit.add("Apple");
		fruit.add("orange");
		fruit.add("banana");
		fruit.add("cherrie");
		
		LinkedList<Integer> price=new LinkedList<>();
		price.add(10);
		price.add(30);
		price.add(50);
		price.add(60);
		
		HashMap<String,Integer> fruitAndPrice =new HashMap<String,Integer>();
		for(int i=0;i<fruit.size();i++) {	
				fruitAndPrice.put(fruit.get(i),price.get(i));
		}
		System.out.println(fruitAndPrice);

	}

}
