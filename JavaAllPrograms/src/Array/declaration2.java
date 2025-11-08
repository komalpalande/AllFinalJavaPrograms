package Array;

import java.util.Scanner;

public class declaration2 {
	public static void main(String args[]) {
//		int[] marks= {80,90,100}; this is the second way of declaring array
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a size of arrays");
		int size=sc.nextInt();//size of array
		int numbers[]= new int [size];//size of array
		System.out.println("Enter a elements of arrays");

		for(int i=0;i<size;i++) {
			numbers[i]=sc.nextInt();//assign value in arrays
			
		}
		for(int i=0;i<numbers.length;i++) {
			System.out.print(numbers[i]+" ");
		}
	}

}
