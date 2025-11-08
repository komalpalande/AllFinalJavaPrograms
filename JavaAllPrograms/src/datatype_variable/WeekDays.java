package datatype_variable;

import java.util.Scanner;

public class WeekDays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Day : ");
		int day = sc.nextInt();
		switch (day) {
		case 1:
			System.out.println("Today is monday");
			break;
		case 2:
			System.out.println("Today is Tuesday");
			break;
		case 3:
			System.out.println("Today is wednesday");
			break;
		case 4:
			System.out.println("Today is Thursday");
			break;
		case 5:
			System.out.println("Today is friday");
			break;
		case 6:
			System.out.println("Today is saturday");
			break;
		case 7:
			System.out.println("Today is sunday");
			break;
		default:
			System.out.println("Enter valid number");
		}
	}

}
