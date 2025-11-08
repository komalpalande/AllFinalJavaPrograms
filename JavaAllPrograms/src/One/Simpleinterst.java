package One;
import java.util.Scanner;

public class Simpleinterst {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		float p,r,t;
		System.out.println("Enter Principal amount");
		p=sc.nextFloat();
		System.out.println("Enter rate");
		r=sc.nextFloat();
		System.out.println("Enter time");
		t=sc.nextFloat();
		float SI=(p*r*t)/100;
		System.out.println("SI :="+SI);
		
		
	}

}
