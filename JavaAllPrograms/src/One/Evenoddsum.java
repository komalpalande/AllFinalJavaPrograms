package One;

import java.util.Scanner;

public class Evenoddsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num;
		num=sc.nextInt();
		int rem;
		int Esum=0;
		int Osum=0;
		while(num>0) {
			rem=num%10;
			if(rem%2==0) {
				Esum=Esum+rem;
			
				
			}
				else
			if(rem%2!=0) {
				Osum=Osum+rem;
				
				
			}
			num=num/10;
			}
		System.out.println("Sum of even number: "+Esum);
		System.out.println("Sum of even number : "+Osum);
		}

	

	}
