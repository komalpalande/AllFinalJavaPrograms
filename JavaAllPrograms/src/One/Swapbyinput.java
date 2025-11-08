package One;
import java.util.Scanner;
public class Swapbyinput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner swap=new Scanner(System.in);
		float a;
		float b;
		float c;
		System.out.println("Enter a number");
		a=swap.nextInt();
		System.out.println("Enter a number");
		b=swap.nextFloat();
		
		System.out.println("number 'a' before swap"+a);
		System.out.println("number 'b' before swap"+b);
		/*a=a+b;
		b=a-b;
		a=a-b;*/
		
		
		c=a;
		a=b;
		b=c;
		System.out.println("number 'a' after swap"+a);
		System.out.println("number 'b' after swap"+b);

	}

}
