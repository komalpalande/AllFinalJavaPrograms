package May2025;

import java.util.Scanner;

public class Greaterthan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int a,b;
     System.out.println("Enter two Number");
     a=sc.nextInt();
     b=sc.nextInt();
     if(a<=b) {
    	 System.out.println("a is smaller than b");
     }
     else {
    	 System.out.println("b is smaller than a");
     }
	}
    
}
