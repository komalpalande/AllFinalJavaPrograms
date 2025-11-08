package One;

import java.util.Scanner;

public class Fact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int num;
		double fact=1;//1 2 6 24 120
		System.out.print("Enter a number: ");
		num=sc.nextInt();
		for(double i=1;i<=num;i++) {//1 2 3 4 5
			fact=fact*i;
			
		}
		//fact=1*1=1
		//fact=1*2=2
		//fact=2*3=6
		//fact=6*4=24
		//fact=24*5=120
		System.out.println(fact);

	}

}
