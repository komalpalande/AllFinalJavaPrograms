package One;

public class Swap3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=20;
		
		System.out.println("Before Swap a:"+a);
		System.out.println("Before Swap b:"+b);
		a=a*b;//a=10*20=200
		b=a/b;//b=200/20=10
		a=a/b;//a=200/10=20
		System.out.println("After Swap a:"+a);
		System.out.println("After Swap b:"+b);

	}

}
