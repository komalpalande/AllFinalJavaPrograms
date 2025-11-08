package String;

public class StringTocharArrayAndArraytoString {

	public static void main(String[] args) {
		
		char ch[]= {'W','e','l','c','o','m','e'};
		String str1=new String(ch);
		System.out.println(str1);
		
		String s1="Hello";
		char arr[]=s1.toCharArray();
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		

	}

}
