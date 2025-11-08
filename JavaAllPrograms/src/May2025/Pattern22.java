package May2025;

public class Pattern22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for (int i = 1; i <= 5; i++) {
			
			for (int j = 1; j <= 5; j++) {
				if (i == 3 || j == 3 ||(i==1&&j==1)||(j==1&&i==2)||(j==4&&i==1))
				{
					
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
//				if( i==1 && j==1) {
//					System.out.print("");
//				}
				
			}
			
			System.out.println();

		}
//		for(int k=0;k<3;k++) {
//			System.out.print("*");
//		}
		

	}

}
