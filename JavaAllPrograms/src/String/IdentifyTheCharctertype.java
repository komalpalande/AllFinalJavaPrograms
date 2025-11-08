package String;

public class IdentifyTheCharctertype {

	public static void main(String[] args) {
		String str="AbCD123@*!bM";
		int cntD=0;
		int cntL=0;
		int cntU=0;
		int cntS=0;
		for(int i=0;i<str.length();i++) {
			
			
		if(str.charAt(i)>='0'&&str.charAt(i)<='9') {
			cntD++;
			System.out.println("DIGIT");
		}
		else if(str.charAt(i)>='a'&&str.charAt(i)<='z') {
			cntL++;
			System.out.println("LOWER");
		}
		else if(str.charAt(i)>='A'&&str.charAt(i)<='Z') {
			cntU++;
			System.out.println("UPPER");
		}
		else {
			cntS++;
			System.out.println("SPECIAl CHARACTER");
		}
	}
		System.out.println();
		System.out.println("Count of Digit Is : "+cntD);
		System.out.println("Count of Lower Is : "+cntL);
		System.out.println("Count of Upper Is : "+cntU);
		System.out.println("Count of Special Character Is : "+cntS);
		System.out.println();
		if((cntD+cntL+cntU+cntS)==str.length()) {
			System.out.println("Count Similar to length");
		}
		else {
			System.out.println("Count not similar to length");
		}

}}
