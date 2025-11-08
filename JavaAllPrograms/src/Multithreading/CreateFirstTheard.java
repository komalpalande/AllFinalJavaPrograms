package Multithreading;

class test extends Thread {
	public void run() { // this is predefine method
		System.out.println("Test");
		System.out.println(Thread.currentThread().getName());
	}
}

class test1 extends Thread {
	public void run() { // this is predefine method
		System.out.println("Test1");
		System.out.println(Thread.currentThread().getName());
	}
}

public class CreateFirstTheard {
	public static void main(String[] args) {
		test t = new test();
		t.start();
		test1 t1 = new test1();
		t1.start();// thread start() method

		System.out.println(Thread.currentThread().getName());
	}

}
