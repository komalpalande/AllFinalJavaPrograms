package One;

import java.util.Scanner;

public class Sumofdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter a number: ");
		num = sc.nextInt();
		int a;
		System.out.print("Enter a number for sum: ");
		a=sc.nextInt();
		// 1234
		int rem;
		int sum = 0; 
		int cnt=0;
		int allsum=0;
		int cntall=0;
		int count=0;
		while (num > 0) {             // 1234>0 123>0 12>0 1>0
			rem = num % 10; 
			allsum=allsum+rem;
			cntall++;
			
			if (rem == a) {
				sum = sum + rem;
				cnt++;
			}
			num = num / 10;
			count=cntall-cnt;

		}
		System.out.println("Sum of all numbers is : "+allsum);
		System.out.println("Sum of repeted  : "+sum);
		System.out.println("Count of repeted number : "+cnt);
		System.out.println("Count of all number is : "+cntall);
		System.out.println("Count of number without repeted number : "+count);
		
	}

}
