package String;

public class PrintEachElementDouble {

	public static void main(String[] args) {
		String str="Abc";
		String str1="";
		for(int i=0;i<str.length();i++) {
//			System.out.print(str.charAt(i)+""+str.charAt(i));
			str1=str1+str.charAt(i)+""+str.charAt(i);
			
		}
		System.out.println(str1);

	}

}
