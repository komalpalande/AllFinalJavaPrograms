package String;

public class Pailendrome {

	public static void main(String[] args) {
		String s="abacaba";
		String s1="";
		for(int i=s.length()-1;i>=0;i--) {
			s1=s1+s.charAt(i);
		}
		if(s1.equals(s)) {
			System.out.println("Pailendrome");
		}
		else {
			System.out.println("Not Pailendrome");
		}

	}

}
