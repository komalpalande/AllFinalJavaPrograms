package Array;

import java.util.Scanner;

public class HomeWorkArray1 {
//Create a 2D array of size 2x3, take input from user and print it in matrix f0rm.
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
      int a[][]= new int[2][3];
      System.out.print("Enter a 6 element: ");
      for(int i=0;i<2;i++) {
    	  for(int j=0;j<3;j++) {
    		  a[i][j]=sc.nextInt();
    	  }
      }
      System.out.println("Matrix is as follow: ");
      for(int i=0;i<2;i++) {
    	  for(int j=0;j<3;j++) {
    		  System.out.print(a[i][j]+" ");
    	  }
    	  System.out.println();
      }
	}

}
