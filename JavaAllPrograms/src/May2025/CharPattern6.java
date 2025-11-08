package May2025;

public class CharPattern6 {

	public static void main(String[] args) {
		 char ch='A';
			for(char i=65;i<=69;i++) {
				for(char j=65;j<=i;j++) {
					System.out.print((char)j+" ");
				}
				System.out.println();
			}
			
			for(int i=68;i>=65;i--) {
				for(int j=65;j<=i;j++) {
					System.out.print((char)j+" ");
				}
				System.out.println();
			}

	}

}
