package One;

import java.util.Scanner;

public class Countdigit {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		// TODO Auto-generated method stub
		int num;
		System.out.print("Enter a number: ");
		num=sc.nextInt();//123
		int rem;
		
		int cnt=0;
		while(num>0) {//123>0 12>0 1>0
			rem=num%10;// 3 2 1
			cnt++;//1 2 3
			num=num/10;//12 1 0
			
		}
		System.out.println(cnt);//3

	}

}
