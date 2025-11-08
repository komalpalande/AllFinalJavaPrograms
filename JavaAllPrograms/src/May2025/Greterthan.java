package May2025;

import java.util.Scanner;

public class Greterthan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number three number");
		int num1;
		int num2;
		int num3;
		num1=sc.nextInt();
		num2=sc.nextInt();
		num3=sc.nextInt();
		if(num1>=num2&&num1>=num3) {
			System.out.println("Number "+num1+" is greater");
		}
		else if(num2>=num1&&num2>=num3) {
			System.out.println("Number "+num2+" is greater");
		}
		else if(num3>=num1&&num3>=num2) {
			System.out.println("Number "+num3+" is greater");
		}
		}

}
