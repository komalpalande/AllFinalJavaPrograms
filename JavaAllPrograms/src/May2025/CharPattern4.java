package May2025;

public class CharPattern4 {

	public static void main(String[] args) {
		char ch='A';
		for(int i=67;i<=71;i++) {
			for(int j=67;j<=i;j++) {
				System.out.print((char)j+" ");
			}
			System.out.println();}
		
		System.out.println("----------------------------------");
		for(int i=71;i>=67;i--) {
			for(int j=67;j<=i;j++) {
				System.out.print((char)j+" ");
			}
			System.out.println();

	}
		System.out.println("----------------------------------");
		
		for(int i=65;i<=90;i++) {
			for(int j=90;j>=i;j--) {
				System.out.print((char)j);
			}
			
			System.out.println();
		}
		}

}
