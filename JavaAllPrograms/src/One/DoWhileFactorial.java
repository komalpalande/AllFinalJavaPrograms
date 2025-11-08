package One;

import java.util.Scanner;

public class DoWhileFactorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int num ;
		System.out.print("Enter a number: ");
		num=sc.nextInt();
//		int fact=1,i=1;
//		do {
//			fact*=i;
//			i++;
//		}while(i<=num);
//		System.out.println("Factorial of "+num+" is: "+fact);
//		
		
		//SECOND WAY OF FACTORIAL
		int fact=1;
		do {
			fact=fact*num;
			num--;
		}while(num>=1);
		System.out.println(fact);

	}

}
