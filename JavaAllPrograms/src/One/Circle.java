package One;
import java.util.Scanner;

public class Circle {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		float r;
		float pi=3.14f;
		System.out.println(" Enter Radious");
		r=sc.nextFloat();
		float Ar= pi*r*r;
		System.out.println("Area of Circle"+Ar);
		float Pr= 2*pi*r;
		System.out.println("Perimeter"+Pr);
		
		
	}

}
