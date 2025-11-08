package One;

import java.util.Scanner;

public class DoWhilehomeWork {

	public static void main(String[] args) {
		int choice,a=0,b=0;
		Scanner sc=new Scanner(System.in);
		
		do {
			
			System.out.println("Enter a Choice 1 to 5 \n1). +\n2). -\n3). *\n4). /\n5). Exit  ");
			choice=sc.nextInt();
			if(choice>=1&&choice<5) {
			System.out.print("Enter two number:  ");
		    a=sc.nextInt();
		    b=sc.nextInt();
		    }
			
		switch(choice) {
		
		case 1:System.out.println("Addition is: "+(a+b));
			break;
		case 2:System.out.println("Substraction is: "+(a-b));
			break;
		case 3:System.out.println("Multiplication is: "+(a*b));
			break;
		case 4:System.out.println("Division is: "+(a/b));
			break;
		case 5:System.out.println("Exit...!");
			break;
		default:
			System.out.println("Enter valid choice....!");
		}
		}while(choice!=5);
		
	
	}

}
