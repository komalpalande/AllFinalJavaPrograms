package One;

import java.util.Scanner;

public class DowhileCountOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number:  ");
		int num=sc.nextInt();
		int rem;
		int temp=num;
		int count=0;
		do {
			rem=num%10;
			count++;
			num=num/10;
		}while(num>0);
		System.out.println("Number of digit in "+temp+" is "+count);

	}

}
	