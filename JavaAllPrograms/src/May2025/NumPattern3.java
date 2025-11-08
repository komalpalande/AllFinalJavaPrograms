package May2025;

public class NumPattern3 {

	public static void main(String[] args) {
		int count=0;
		for(int i=1;i<=5;i++) {
//			i=1 i<=5
//			i=2 i<=5
//			i=3 i<=5
//			i=4 i<=5
//			i=5 i<=5
//			i=6 i<=5 F
			for(int j=1;j<=i;j++) {
//				j=1;j<=i                                     
//				j=1;j<=2 j=2;j<=2                            
//				j=1;j<=3 j=2;j<=3 j=3;j<=3                   
//				j=1;j<=4 j=2;j<=4 j=3;j<=4 j=4;j<=4          
//				j=1;j<=5 j=2;j<=5 j=3;j<=5 j=4;j<=5 j=5;j<=5 
				
				count++;
//				0+1=1
//				1+1=2 2+1=3
//				3+1=4 4+1=5 5+1=6
//				6+1=7 7+1=8 8+1=9 9+1=10
//				10+1=11 11+1=12 12+1=13 13+1=14 14+1=15 
				System.out.print(count+" ");
//				Print=   1
//			    print=   2 3
//			    print=   4 5 6
//			    Print=   7 8 9 10
//			    Print=   11 12 13 14 15 
			}
			System.out.println();
		}

	}

}
