package One;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		int num=2;
		int num1=num;
		int temp=num;
		int rem;
		int cnt=0;
		while(num>0)
		{
			rem = num%10;
			cnt++;
			num = num/10;//0
		}
		//System.out.println(cnt);
		int rem1;
		double sum=0;
		while(num1>0)
		{
			rem1 = num1%10;
			sum = sum + Math.pow(rem1, cnt);
			num1 = num1/10;
		}
		//System.out.println(sum);//153.0
		if(sum==temp) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not Armstrong");
		}
		
	}
	
	

}
