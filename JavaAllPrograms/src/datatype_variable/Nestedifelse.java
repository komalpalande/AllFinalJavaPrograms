package datatype_variable;

import java.util.Scanner;

public class Nestedifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
    int num1;
    System.out.print("Enter a number1: ");
    num1=sc.nextInt();
    int num2;
    System.out.print("Enter a number2: ");
    num2=sc.nextInt();
    int num3;
    System.out.print("Enter a number3: ");
    num3=sc.nextInt();
   if(num1==num2&&num2==num3) {
	   System.out.println("numbers are same");
		
	   }
   else {
    if(num1>num2) {
    	if(num1>num3) {
    		System.out.println("num1 is greater");
    	}
    	else {
    		System.out.println("num3 is greater");
    	}
    }
    else {
    	if(num2>num3) {
    		System.out.println("num2 is greater");
    	}
    	else {
    		System.out.println("num3 is greater");
    	}
    }
	}

}}
