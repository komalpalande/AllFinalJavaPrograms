package String;

public class CheckEquality {

	public static void main(String[] args) {
		String str1=new String("Hello");
		String str2=new String("Hello");
		String str3="Hello";
		String str4="Hello";
		
		
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());
		System.out.println(str3.hashCode());
		System.out.println(str4.hashCode());
		
		System.out.println(str1.equals(str2));//it compair using hash code 
		System.out.println(str2.equals(str3));
		System.out.println(str3.equals(str4));
		System.out.println(str4.equals(str1));
		
		System.out.println();
		
		
		System.out.println(str1==str2);
		System.out.println(str2==str3);// here compair using memory location
		System.out.println(str3==str4);
		System.out.println(str4==str1);
		
		System.out.println();
		
		System.out.println(System.identityHashCode(str1));
		System.out.println(System.identityHashCode(str2));//object has diffrent
		System.out.println(System.identityHashCode(str3));// and literals have same code
		System.out.println(System.identityHashCode(str4));

		
		
	}

}
