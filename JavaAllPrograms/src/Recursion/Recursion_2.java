package Recursion;

public class Recursion_2 {
	public static void print(int num) {
		if(num==11) {
			return;
		}
		print(num+1);
		System.out.println(num);
	}


	public static void main(String[] args) {
		int num=1;
		print(num);
		
		
	}

}




//                SECOND WAY





//	public static void print(int num) {
//		if(num==0) {
//			return;
//		}
//		
//		System.out.println(num);
//        print(num-1);
//	}
//
//
//	public static void main(String[] args) {
//		int num=10;
//		print(num);
//		
//		
//	}
//}



