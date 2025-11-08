package homework;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number :  ");
		int num=sc.nextInt();
		int num1=num;
		int temp=num;
		int cnt=0;
		int rem;
		while(num>0) {
			rem=num%10;
			cnt++;
			num=num/10;
		}
		double sum=0;
		int rem1;
		while(num1>0) {
			rem1=num1%10;
			sum=sum+Math.pow(rem1,cnt);
			num1=num1/10;
			
		}
		if(sum==temp) {
			System.out.println("Aramstrong");
		}
		else {
			System.out.println("not Aramstrong");
		}
		
		
		
		
	}

}
