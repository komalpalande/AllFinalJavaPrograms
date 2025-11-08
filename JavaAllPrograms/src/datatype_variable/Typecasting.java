package datatype_variable;

public class Typecasting {

	public static void main(String[] args) {
		//Widining
//		System.out.println("Widining Typecasting");
//		long a=1000000000l;
//		System.out.println(a);
//		float b=a;
//		System.out.println(b);
//		
//		
//		//Narrowing
//		System.out.println("Narrowing Typecasting");
//		double c= 4000;
//		System.out.println(c);
//		byte d=(byte)c;
//		System.out.println(d);
//		
//		
//		System.out.println("Widining Typecasting");
//		float e=1048.2344f;
//		System.out.println(e);
//		double f=e;
//		System.out.println(f);
//		
		
		/////,,,,____SELF LOGIC____,,,,////
		
		System.out.println("Typecasting with the help of swipping");
		int q=10;
		float r=20.0f;
		System.out.println("swaping start");
		r=q+r;
		int t= (int)(q-r);
		q=t;
		r=q-r;
		System.out.println("Widining Typecasting"+q+r);
		
	}

}
