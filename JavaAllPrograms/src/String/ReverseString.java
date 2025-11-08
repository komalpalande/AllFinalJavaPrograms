package String;

public class ReverseString {

	public static void main(String[] args) {
		String str="ToReverse The String ";
		char ch[]=str.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			System.out.print(ch[i]);
			
		}

	}

}
