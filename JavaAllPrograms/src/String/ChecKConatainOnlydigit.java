package String;

public class ChecKConatainOnlydigit {

	public static void main(String[] args) {
		String s="1234";
		int cnt=0;
	for(int i=0;i<s.length();i++) {
		if(s.charAt(i)>='0'&& s.charAt(i)<='9') {
			cnt++;
		}
	}
	if(cnt==s.length()){
		System.out.println("String Contain only digit");
	}
	else {
		System.out.println("String contain both digit and character");
	}

	}

}
