package datatype_variable;

public class Operater {

	public static void main(String[] args) {
		int a=20,b=10;
		System.out.println("-----ARITHMETIC OPERATER-----");
		System.out.println("Additon is: "+(a+b));
		System.out.println("Subtraction is: "+ (a-b));
		System.out.println("Multiplicatin is: "+(a*b));
		System.out.println("Division is: "+(a/b));
		System.out.println("Modulas is: "+(a%b));
		System.out.println("-----RELATIONAL OPERATER-----");
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println("-----LOGICAL OPERATER-----");
		System.out.println((a>0)&&(a>0));
		System.out.println((b>a)&&(a>b));
		System.out.println((a+b==40)||(a*b!=0));
		System.out.println("-----ASSIGNMENT OPERATER-----");
		//System.out.println(a);
		a+=5;
		System.out.println(a);
		a-=5;
		System.out.println(a);
		a*=5;
		System.out.println(a);
		a/=5;
		System.out.println(a);	
		a%=5;
		System.out.println(a);
		System.out.println("-----UNARY OPERATER-----");
		System.out.println(a++);
		System.out.println(++a);
		System.out.println(a++);
		System.out.println(a--);
		System.out.println(--a);
		System.out.println(a--);
		System.out.println(a);
		int z=5;
		System.out.println(--z +" "+ z++ +" "+ z-- +" "+ ++z);
		System.out.println(++z +" "+ z-- +" "+ --z);
	}

}
