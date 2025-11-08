package May2025;

import java.util.Scanner;

public class Elseif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num;
		num=sc.nextInt();
		if(num>0) {
			System.out.println("Number "+num+" is positive");
		}
		else if(num<0) {
			System.out.println("Number "+num+" is negative");
		}
		else {
			System.out.println("Number "+num+" is zero");
		}

	}

}
