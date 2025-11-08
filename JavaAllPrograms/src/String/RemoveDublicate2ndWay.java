package String;

public class RemoveDublicate2ndWay {

	public static void main(String[] args) {
		String s = "abcbac";

		for (int i = 0; i < s.length(); i++) {
			int cnt = 0;
			for (int j = 0; j < i; j++) {
				if(s.charAt(i)==s.charAt(j)){
					cnt++;
				}
			}
			if(cnt==0) {
				System.out.print(s.charAt(i));
			}
		}

	}
}
