package Recursion;
public class Recursion_1 {
	public static void print(int num) //1
	{
		if(num==6) { //1==11 F
			return;
		}
		
		System.out.println(num); //1
		print(num+1); //2
	}
//	public static void print(int num) //2
//	{
//		if(num==11) { //2==6 F
//			return;
//		}
//		
//		System.out.println(num); //2
//		print(num+1); //3
// }
	
//	public static void print(int num) //3
//	{
//		if(num==11) { //3==6 F
//			return;
//		}
//		
//		System.out.println(num); //3
//		print(num+1); //4
//}	
	
//	public static void print(int num) //4
//	{
//		if(num==11) { //4==6 F
//			return;
//		}
//		
//		System.out.println(num); //4
//		print(num+1); //5
//}	
	
//	public static void print(int num) //5
//	{
//		if(num==11) { //5==6 F
//			return;
//		}
//		
//		System.out.println(num); //5
//		print(num+1); //6
//}	
	
//	public static void print(int num) //6
//	{
//		if(num==11) { //6==6 T
//			return;
//		}
//		
//		System.out.println(num); //
//		print(num+1); //
//}	

	public static void main(String[] args) {
		
	int num=1;
	print(num);

	}

}
