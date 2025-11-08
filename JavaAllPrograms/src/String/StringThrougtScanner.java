package String;

import java.util.Scanner;

public class StringThrougtScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a String1: ");
		String str1=sc.next();//a
		System.out.print("Enter a String2: ");
		String str2=sc.next();//a
		
		
		System.out.println(str1==str2);//false
		System.out.println(str2==str1);//false
		
		
		System.out.println(str1.compareTo(str2));//0
		
		str1=str1.concat("Welcome");
		System.out.println(str1);//aWelcome
		
		System.out.println(str1.concat("Hi"));//aWelcomeHi
		
        str1.concat("Hello");
        System.out.println(str1);//aWelcome
        
        System.out.println(str1);//aWecome
	}

}
