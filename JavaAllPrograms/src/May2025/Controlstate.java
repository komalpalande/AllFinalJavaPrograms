package May2025;

import java.util.Scanner;

public class Controlstate {

	public static void main(String[] args) {
		Scanner age=new Scanner(System.in);
		System.out.println("Enter age");
		int ag;
		ag=age.nextInt();
		if(ag>18) {
			System.out.println("Can Vote");
		}
		//System.out.println("Can not Vote");
	}
          
}



