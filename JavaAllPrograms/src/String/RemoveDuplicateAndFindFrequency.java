package String;

public class RemoveDuplicateAndFindFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "aaabbzbbccczz";

		int cnt1 = 0;
		for (int i = 0; i < s1.length(); i++) {
			int cnt = 0;
			cnt1 = 0;
			for (int j = 0; j < i; j++) {

				if (s1.charAt(i) == s1.charAt(j)) {
					cnt++;
					cnt1++;
				}
				cnt1 = cnt1 + cnt;

			}
			if (cnt == 0) {
				//System.out.println(s1.charAt(i));
				for(int k=0;k<s1.length();k++) {
					if(s1.charAt(i)==s1.charAt(k)) {
						cnt++;
					}
				}
				System.out.println(s1.charAt(i)+" Count is:= "+cnt);

			}

		}

	}
}
