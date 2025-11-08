package String;

public class CovertStringToCharArray {
// Converting String to character array without using to tocharArray
	public static void main(String[] args) {
		String s="Hello";
		char ch[]=new char[s.length()];
		for(int i=0;i<s.length();i++) {
			ch[i]=s.charAt(i);
			
			
		}
		for(int i=0;i<ch.length;i++) {
		System.out.print(ch[i]);
		}
	}

}
