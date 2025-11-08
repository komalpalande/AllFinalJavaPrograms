package String;

public class Repalce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "Hello";
		char ch = 'Z';
		char[] charray = str1.toCharArray();
		for (int i = 0; i < charray.length; i++) {

			if (charray[i] == 'H') {
				charray[i] = ch;
			}
			System.out.print(charray[i]);
		}
		
		
		
		////BY USING REPALCE METHOD
		System.out.println(str1.replace('H', 'Z'));

	}

}


