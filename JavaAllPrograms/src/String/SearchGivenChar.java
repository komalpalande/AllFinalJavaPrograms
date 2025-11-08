package String;

public class SearchGivenChar {

	public static void main(String[] args) {
		String s="abcbac";
		char ch='b';
		int cnt=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				cnt++;
			}
		}
		if(cnt==0) {
			System.out.println("Char not found");
		}
		else {
			System.out.println("Char found and frequency is: "+cnt);
		}
	
	}

}
