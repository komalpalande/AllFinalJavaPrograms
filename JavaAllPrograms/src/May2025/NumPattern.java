package May2025;

public class NumPattern {

	public static void main(String[] args) {
		for(int i =1;i<=5;i++) {
			//i=1 i=2 i=3 i=4 i=5
			
			int num=i;//num=1 2 3 
			for(int j=1;j<=i;j++) {
				// j=1 j<=iT
				// j=1 j<=2T:: j=2 j<=2T
				// j=1 j<=3T:: j=2 j<=3T:: j=3 j<=3T
				// j=1 j<=4T:: j=2 j<=4T:: j=3 j<=4T:: j=4 j<=4T
				// j=1 j<=5T:: j=2 j<=5T:: j=3 j<=5T:: j=4 j<=5T:: j=5 j<=5T
				
				System.out.print(num+" " );//1 
				                           //2 6
				num=num+5-j;// 3           //3 7 10
			}                              //4 8 11 13
			                               //5 9 12 14 15
			System.out.println();
		}

	}

}
