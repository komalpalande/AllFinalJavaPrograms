package One;
import java.util.Scanner;
public class Addition {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
	int a;
	int b;
	byte c;
	long d;
	short e;
	float f;
	double g;
	System.out.println("Enter a,b,c,d,e,f,g:");
	a=sc.nextInt();
	b=sc.nextInt();
	c=sc.nextByte();
	d=sc.nextLong();
	e=sc.nextShort();
	f=sc.nextFloat();
	g=sc.nextDouble();
	
//	int c=a+b;
	
	//System.out.println("add="+ a+b);
	System.out.println(a+b+c+d+e+e+g);
}

}
