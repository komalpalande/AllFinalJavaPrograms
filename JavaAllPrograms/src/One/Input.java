package One;
import java.util.Scanner;
public class Input {

		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number");
			int m1,m2,m3,m4,m5;
			m1=sc.nextInt();
			m2=sc.nextInt();
			m3=sc.nextInt();
			m4=sc.nextInt();
			m5=sc.nextInt();
			
			int sum=m1+m2+m2+m4+m5;
			System.out.println("Sum"+sum);
			float avg=sum/5;
			System.out.println("avrage:="+avg);
			
		}


}
