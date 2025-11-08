package May2025;

public class NumPattern6 {

	public static void main(String[] args) {
		for(int i=5;i>=1;i--) {
//			        i=5 i>=1T  
//					i=4 i>=4T  
//					i=3 i>=1T  
//					i=2 i>=1T  
//					i=1 i>=1T
					
			for(int j=1;j<=i;j++) {
//		[i=5]		j=1 j<=iT   j=2 j<=iT   j=3 j<=iT   j=4 j<=iT   j=5 j<=iT  
//		[i=4]       j=1 j<=iT   j=2 j<=iT   j=3 j<=iT   j=4 j<=iT
//		[i=3]       j=1 j<=iT   j=2 j<=iT   j=3 j<=iT 
//		[i=2]       j=1 j<=iT   j=2 j<=iT   	
//		[i=1]       j=1 j<=iT      	
				System.out.print(j+" ");
			}
			System.out.println();
		}

	}

}
