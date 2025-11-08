package StingBuilderAndStringBuffer;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringTokenizer str = new StringTokenizer("Here_is_String_Buffer_Demo", "_");
		System.out.println("ToKen Count: " + str.countTokens());
		while (str.hasMoreTokens()) {
			System.out.println(str.nextToken());
		}

	}

}
