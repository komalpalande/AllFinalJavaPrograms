package One;

import java.util.Scanner;

public class Palendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number");
		int num=0;
		num=sc.nextInt();//35284
		int t=num;
		int rem=0;
	    int rev=0;//48253
		
		while(num>0) {//35284>0 3548>0 354>0 35>0 3>0 0>0f
			rem=num%10;// 4 8 2 5 3
			rev=rev*10+rem;
			//rev=0+4=4
			//rev=40+8=48
			//rev=480+2=482
			//rev=4820+5=4825
			//rev=48250+3=48253
			num=num/10;//3528 352 35 3 0
			
		}
		
		if(rev==t) {
			System.out.println("P");
		}
		else {
			System.out.println("N");
		}

	}

}
