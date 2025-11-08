package Recursion;

public class Sum {
	
	
// A function call itself again and again until reach the test case or base case it is known as recursion 	
	

	public static int sum(int num) //3
	{
		if (num == 0) //3==0 F
		{
			return 0;
		} else {
			return num + sum(num - 1); //3 +sum(2) --> 3+3=6
		}
	}
	
	
	
//	public static int sum(int num) //2
//	{
//		if (num == 0) //2==0 F
//		{
//			return 0;
//		} else {
//			return num + sum(num - 1); //2 +sum(1) --> 2+1=3
//		}
	
//	public static int sum(int num) //1
//	{
//		if (num == 0) //1==0 T
//		{
//			return 0;
//		} else {
//			return num + sum(num - 1); //1 +sum(0) --> 
//		}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 3;
		System.out.println(sum(num));

	}

}
