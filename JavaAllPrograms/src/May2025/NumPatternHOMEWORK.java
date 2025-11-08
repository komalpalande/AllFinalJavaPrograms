package May2025;

public class NumPatternHOMEWORK {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
//		for(int i=4;i>=1;i--) {
//			for(int j=1;j<=i;j++) {
//				System.out.print(j);
//			}
//			System.out.println();
			 
			
			
			for(int i=1;i<=5;i++) {
				//i=1 i<=5
				//i=2 i<=5
				//i=3 i<=5
				//i=4 i<=5
				//i=5 i<=5
				for(int j=1;j<5-i+1;j++) {
			//i=1		//j=1 j<5-1+1=j<5:: j=2 j<5:: j=3 j<5:: j=4 j<5:: j=5 j<5False
			//i=2		//j=1 j<5-1+1=j<4:: j=2 j<4:: j=3 j<4:: j=4 j<4:: False
			//i=3		//j=1 j<5-1+1=j<3:: j=2 j<3:: j=3 j<3::  False		
			//i=4		//j=1 j<5-1+1=j<2:: j=2 j<2::  False
					
					System.out.print(j);
				}
				System.out.println();
			}
			
			
			
			
//		}
	}

}
