package May2025;

public class NumPattern4 {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			//i=1 i<=5
			//i=2 i<=5
			//i=3 i<=5
			//i=4 i<=5
			//i=5 i<=5
			for(int j=i;j>=1;j--){
				//j=1 j>=1 T
				//j=2 j>=1 // j=1 j>=1
				//j=3 j>=1 // j=2 j>=1 // j=1 j>=1
				//j=4 j>=1 // j=3 j>=1 // j=2 j>=1 //j=1 j>=1
				//j=5 j>=1 //j=4 j>=1 // j=3 j>=1 // j=2 j>=1 //j=1 j>=1 
				System.out.print(j+" ");
				// 1
				// 2 1
				// 3 2 1
				// 4 3 2 1
				// 5 4 3 2 1
			}
			
			System.out.println();
		}

	}

}
