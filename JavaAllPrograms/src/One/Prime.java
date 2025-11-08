package One;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number ");
		int n;
		int cnt = 0;
		n = sc.nextInt();// 5
		for (int i = 1; i <= n; i++)// 1<=5 2<=5 3<=5 4<=5 5<=5
		{
			if (n % i == 0) {
				// 5%1==0 5%2==0f 5%3==0f 5%4==0f 5%5==0

				cnt++;// (5%1==0 5%5==0 )=2cnt

			}
		}
		if (cnt == 2) {// true
			System.out.println("Prime");// number is prime
		} else {
			System.out.println("Not Prime");
		}

	}

}
