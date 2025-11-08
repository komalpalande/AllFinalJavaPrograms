package String;

public class VowelsAndConsonent {

	public static void main(String[] args) {
		String s1 = "astoiobckshddovxe";
		String vowel = "";
		String con = "";
		int cnt1 = 0;
		int cnt2 = 0;
		for (int i = 0; i < s1.length(); i++) {
			if (s1.charAt(i) == 'a' || s1.charAt(i) == 'e' || s1.charAt(i) == 'i' || s1.charAt(i) == 'o'
					|| s1.charAt(i) == 'u') {
				cnt1++;
				vowel = vowel + s1.charAt(i);
			} else {
				cnt2++;
				con = con + s1.charAt(i);
			}
		}
		System.out.println("Vowels: " + vowel + " & Count is := " + cnt1);
		System.out.println("Consonants: " + con + " & Count is := " + cnt2);
	}
	 

}
