package String;

public class ReversThroughWord {

	public static void main(String[] args) {
		String str1 =new String("Hii_I_am_Reverse_String_Program_2");
		String arr[]=str1.split("_");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println("Length of String is: "+str1.length());
		System.out.println("Length of array is: "+arr.length);

	}

}
