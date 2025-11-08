package datatype_variable;

import java.util.Scanner;

public class EvenoddPostiveNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    int num;
	    System.out.print("Enter a number: ");
	    num=sc.nextInt();
	    if(num==0) {
	    	System.out.println("Number is Zero");
	    }
	    else {
	    if(num>0) {
	    	if(num%2==0) {
	    		System.out.println("Number is positive and even");
	    	}
	    	else {
	    		System.out.println("Number is positive odd");
	    	}
	    	
	    }
	    else {
	    	if(num%2==0) {
	    		System.out.println("Number is negative and even");
	    	}
	    	else {
	    		System.out.println("Number is negative odd");
	    	}
	    	
	    }

	}
	}
}
