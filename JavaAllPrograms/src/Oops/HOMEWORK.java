package Oops;

class Homework1 {
	void sum() {
		int num = 10;
		int sum = 0;
		for (int i = 1; i <= num; i++) {
			sum = sum + i;

		}
		System.out.println("Sum is : " + sum);
	}

	void harshad() {
		int n = 11;
		int temp = n;
		int sum = 0;
		int rem;
		int i = 1;
		while (n > 0) {
			rem = n % 10;
			sum = sum + rem;
			n = n / 10;
		}
		if (temp % sum == 0) {
			System.out.println("Harshad");
		} else {
			System.out.println("Not Harshad");
		}

	}

	void Armstrong() {
		int n = 153;
		int temp = n;
		int num1 = n;
		int cnt = 0;
		int rem;
		while (n > 0) {
			rem = n % 10;
			cnt++;
			n = n / 10;
		}
		double sum1 = 0;
		while (temp > 0) {
			int rem1 = temp % 10;
			sum1 = sum1 + Math.pow(rem1, cnt);
			temp = temp / 10;

		}
		if (sum1 == num1) {
			System.out.println("Armstrong");
		} else {
			System.out.println("Not Armstrong");
		}

	}

	void palindrome() {
		int rem;
		int rev = 0;
		int n1 = 1234;
		int temp = n1;
		while (n1 > 0) {
			rem = n1 % 10;
			rev = rev * 10 + rem;
			n1 = n1 / 10;
		}
		if (temp == rev) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}

	void cnt() {
		int num=1234;
		int cnt=0;
		while(num>0) {
			//int rem=num%10;
			cnt++;
			num=num/10;
			
		}
		System.out.println("Count is : "+ cnt);

	}
}
public class HOMEWORK {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		create class as test
//		have 5 method
//		1-> sum from 1 to 10
//		2-> harshad number
//        3-> armstrong
//        4-> palindrome
//        5-> count of digit
		Homework1 obj=new Homework1();
		obj.sum();
		obj.harshad();
		obj.Armstrong();
		obj.palindrome();
		obj.cnt();
		
		
	}

}
