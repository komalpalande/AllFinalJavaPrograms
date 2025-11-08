package datatype_variable;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a age : ");
		int age=sc.nextInt();
		System.out.print("Enter card validity : ");
		boolean hascard=sc.nextBoolean();
		if(age>=18) {
			System.out.println("You are eligible for vote");
			if(hascard) {
			System.out.println("You can vote");
			}
			else {
				System.out.println("but you dont have id card");
			}
			
		}
		else {
			System.out.println("You are not eligible for voting");
		}
				
	}

}
