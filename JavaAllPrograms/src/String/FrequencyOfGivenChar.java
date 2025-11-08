package String;

public class FrequencyOfGivenChar {

	public static void main(String[] args) {
		String s="anabdhabcabcsbacsbaa";
		char ch='a';
		int cnt=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				cnt++;
			}
		}
		System.out.println("Count of "+ch+" is: "+cnt);
	}

}
