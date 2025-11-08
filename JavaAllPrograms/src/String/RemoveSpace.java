package String;

public class RemoveSpace {

	public static void main(String[] args) {
		String s="    Hey There is java lecture  ";
		System.out.println(s.length());
		System.out.println(s.trim().length());//Remove starting and ending space
         System.out.println(s.contains(" " ));// To checking element
         System.out.println(s.contentEquals("    Hey There is java lecture  "));
         
	}

}
