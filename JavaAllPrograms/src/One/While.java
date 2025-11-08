package One;

import java.util.Scanner;

public class While {

	public static void main(String[] args) {
		Scanner ob = new Scanner(System.in);
		int num;
		System.out.println("Enter a number: ");
		num = ob.nextInt();// 123
		int rem;
		while (num > 0) // 123>0 12>0 1>0
		{
			rem = num % 10;// 3 2 1
			System.out.print(rem + " ");
			num = num / 10;// 12 1 0
		}

	}

}
