package One;

public class Conversion {

	public static void main(String[] args) {
		int days=770;
		int year=days/365;
		System.out.println("Year := "+year);//1
		int rem=days%365;
		//System.out.println("rem:= "+rem);//185
		int months=rem/30;
		System.out.println("Months := "+months);//5
		int rem2=rem%30;
		//System.out.println("rem2:= "+rem2);//5
        int week=rem2/7;
        System.out.println("week:= "+week);//0
        int day=rem2%7;
        System.out.println("day:= "+day);//5
	}

}
