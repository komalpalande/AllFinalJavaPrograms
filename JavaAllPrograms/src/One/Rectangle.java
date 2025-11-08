package One;
import java.util.Scanner;

public class Rectangle {

	public static void main(String[] args) {
		int l,b;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter length");
		l=sc.nextInt();
		System.out.println("Enter breath");
		b=sc.nextInt();
		float ar=l*b;
		System.out.println("Area is "+ar);
		int pr= 2*(l+b);
		System.out.println("Perimeter"+pr);

	}

}
