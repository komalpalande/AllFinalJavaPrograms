package StingBuilderAndStringBuffer;

public class StringBuilderdemo {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Hello");
		System.out.println(sb);
		
		//to add any string or data at the end of string
		sb.append(" There ");
		System.out.println(sb);
		
		//to check character at specific location
		System.out.println(sb.charAt(4));
		
		
		//for reversal of string
		sb.reverse();
		System.out.println(sb);
		
		//after reversal character at specific location
		System.out.println(sb.charAt(4));
		
		//repeat the string
		sb.repeat(sb, 1);
		System.out.println(sb);
		
		//reverse the string
		sb.reverse();
		System.out.println(sb);

		
		// Add character at first of the string
		sb.insert(0, "M");
		System.out.println(sb);
		
		
		// to insert String in specific location
		sb.insert(6, " Dharane");
		System.out.println(sb);
		
		
		//Replace the character or String in Specific location
		sb.replace(14, 32, "");
		System.out.println(sb);
		
		
		//Delete a specific character or String
		sb.delete(0, 1);
		System.out.println(sb);
		
		
		//check a length of String
	    System.out.println(sb.length());
	    
	    
	    //Convert String builder into String 
	    String str=sb.toString();
	    System.out.println(str); 
	    
	    
	    //concate the string
	    System.out.println(str.concat("Hello "));
	    System.out.println(str);
	    
	    System.out.println(str.toUpperCase());
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}

}
