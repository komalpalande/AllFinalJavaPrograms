package String;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Listen11";
		String s2="Slient11";
		if(s1.length()==s2.length()) {
			
			char ch[]=s1.toLowerCase().toCharArray();
			char ch1[]=s2.toLowerCase().toCharArray();
			Arrays.sort(ch);
			Arrays.sort(ch1);
			if(Arrays.equals(ch, ch1)) {
				System.out.println("Anagram");
			}else {
				System.out.println("Not Anagram");
			}
		}
		else {
			System.out.println("Not Anagram");
		}

	}

}
