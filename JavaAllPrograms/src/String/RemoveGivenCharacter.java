package String;

public class RemoveGivenCharacter {

	public static void main(String[] args) {
		String s="Hello";
		char ch='e';
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)!=ch) {
				System.out.print(s.charAt(i));
			}
		}

	}

}
