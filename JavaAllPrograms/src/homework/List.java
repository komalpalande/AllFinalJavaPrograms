package homework;

import java.util.*;

public class List {

	public static void main(String[] args) {
		ArrayList<String> words = new ArrayList<>(Arrays.asList("Komal", "Rajashree", "Nikita"));
		HashMap<Character, Integer> charCnt = new HashMap<Character, Integer>();
		for (String word : words) {
			for (char ch : word.toCharArray()) {
				if (charCnt.containsKey(ch)) {
					int cnt = charCnt.get(ch);
					charCnt.put(ch, cnt+1);
				} else {
					charCnt.put(ch, 1);
				}
			}}
			System.out.println(charCnt);
			
		

	}

}