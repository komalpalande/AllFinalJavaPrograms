package One;

import java.util.Scanner;

public class Harshad {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num;
		num=sc.nextInt();
		int temp=num;
		int sum=0;
		int rem=0;
		while(num>0) {
		 rem=num%10;
			
			sum=sum+rem;
			num=num/10;
		}
			if(temp%sum==0) {
				System.out.println("Harshad");
			}
			else {
				System.out.println("Not");
			
		}
	}

}
