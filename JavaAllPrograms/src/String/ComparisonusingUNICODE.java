package String;

public class ComparisonusingUNICODE {

	public static void main(String[] args) {
		String s1="Hefshine Software ltd";
		String s2="Hefshine Software";
		char ch1=s1.charAt(1);
		char ch2=s2.charAt(7);
		
		int unicode1=s1.charAt(1);
		int unicode2=s2.charAt(7);
		
		System.out.println("Char at 5 of String 1 "+ch1+" Unicode : "+unicode1);
		System.out.println("Char at 5 of String 2 "+ch2+" Unicode : "+unicode2);
		System.out.println(s1.compareTo(s2));
		

	}

}
