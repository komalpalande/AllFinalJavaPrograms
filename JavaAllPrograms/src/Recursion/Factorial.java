package Recursion;

public class Factorial {
	
	public static int fact(int num) //5
	{
		if(num==1)//5==1 F
		{
		return 1;	
		}
		else {
			return num*fact(num-1); //5*fact(4)   --> 5*24-->120
		}
	}
	
	
//	public static int fact(int num) //4
//	{
//		if(num==1)//4==1 F
//		{
//		return 1;	
//		}
//		else {
//			return num*fact(num-1); //4*fact(3)  --> 4*6-->24
//		}
//	}
	
	
//	public static int fact(int num) //3
//	{
//		if(num==1)//3==1 F
//		{
//		return 1;	
//		}
//		else {
//			return num*fact(num-1); //3*fact(2) --> 3*2-->6
//		}
//	}
	
	
//	public static int fact(int num) //2
//	{
//		if(num==1)//2==1 F
//		{
//		return 1;	
//		}
//		else {
//			return num*fact(num-1); //2*fact(1)//1 --> 2
//		}
//	}
	
	
//	public static int fact(int num) //1
//	{
//		if(num==1)//==1 T
//		{
//		return 1;	
//		}
//		else {
//			return num*fact(num-1); 
//		}
//	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=5;
		int x=fact(num);
		System.out.println(x);
		

	}

}
