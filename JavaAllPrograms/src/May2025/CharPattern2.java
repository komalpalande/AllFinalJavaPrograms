package May2025;

public class CharPattern2 {

	public static void main(String[] args) {
		 char ch='A';
		for(char i=65;i<=69;i++) {
			for(char j=65;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		System.out.println("------------------------------------------");

		for(char i=65;i<=69;i++) {
			for(char j=65;j<=i;j++) {
				System.out.print(i);
				
			}
			System.out.println();
		}
	}

}
