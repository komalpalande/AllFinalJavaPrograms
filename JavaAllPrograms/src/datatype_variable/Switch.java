package datatype_variable;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter num1: ");
		int num1=sc.nextInt();
		System.out.print("Enter num2: ");
		int num2=sc.nextInt();
		System.out.println("Enter choice for operation\n1.+\n2.-\n3.*\n4./\n5.%");
		int operater=sc.nextInt();
		switch(operater) {
		case 1:
			System.out.println("Addition is: "+(num1+num2));
			break;
		case 2:
			System.out.println("Subtraction is: "+(num1-num2));
			break;
		case 3:
			System.out.println("Multiplication is: "+num1*num2);
			break;
		case 4:
			System.out.println("Division is: "+num1/num2);
			break;
		case 5:
			System.out.println("Modulus is: "+num1%num2);
			break;
			default:
				System.out.println("Enter valid number ");
		}
		
	}

}
