package Array;

public class RemovingElement {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 6 };
		int ele = 3;
		int cnt = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == ele) {
				cnt++;
			}
		}
		if (cnt == 0) {
			System.out.println("element not found");
		} else {
			for (int i = 0; i < a.length; i++) {
				if (a[i] == ele) {
				} else {
					System.out.print(a[i] + " ");
				}
			}
		}
	}
}
