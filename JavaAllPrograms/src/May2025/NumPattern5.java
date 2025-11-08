package May2025;

public class NumPattern5 {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
//			i=1 i<=5T
//			i=2 i<=5T
//			i=3 i<=5T
//			i=4 i<=5T
//			i=5 i<=5T
//			i=6 i<=6F
			for(int j=1;j<=i;j++) {
//			[i=1]	j=1 j<=iT
//			[i=2]	j=1 j<=iT j=2 j<=2T
//			[i=3]	j=1 j<=iT  j=2 j<=iT  j=3 j<=iT
//			[i=4]	j=1 j<=iT  j=2 j<=iT  j=3 j<=iT	j=4 j<=iT
//			[i=5]	j=1 j<=iT  j=2 j<=iT  j=3 j<=iT	j=4 j<=iT j=5 j<=iT
				
						
				
				System.out.print(j+" ");
			}
			for(int k=i-1;k>=1;k--) {
				System.out.print(k+" ");
				
			}
			System.out.println();
			
		}
		

	}

}
