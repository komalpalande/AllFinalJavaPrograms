package Array;

public class AccessElement {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 2, 5, 6, 7, 8, 6, 9 };
		int cnt = 0;
		for (int i = 1; i < a.length; i++) {
			if (a[i] == 2) {
				cnt++;
			}
			 System.out.print(a[i]+" ");
		}
		System.out.println();
		System.out.println(cnt);
	}

}
