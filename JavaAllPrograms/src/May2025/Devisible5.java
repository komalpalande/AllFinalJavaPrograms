package May2025;

import java.util.Scanner;

public class Devisible5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a number");
		int num;
		num = sc.nextInt();
		
		if(num%5==0) {
			System.out.println(num+" Number is divisible by 5");
			
		}
		else {
			System.out.println(num+" Number is not devisible by 5");
		}

	}

}
