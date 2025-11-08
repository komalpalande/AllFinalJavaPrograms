package May2025;

import java.util.Scanner;

public class Gread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int marks;
		marks=sc.nextInt();
		if(marks>100) {
			System.out.println("You Enter invalid marks");
		}
		else if(marks>=90) {
			System.out.println("Gread A");
		}
		else if(marks>=75) {
			System.out.println("Gread B");
		}
		 else if(marks>=60) {
		System.out.println("Gread C");
		}
		else if(marks>=35) {
			System.out.println("Gread D");
			
		}
		else
			System.out.println("Your are fail ");
	}

}
