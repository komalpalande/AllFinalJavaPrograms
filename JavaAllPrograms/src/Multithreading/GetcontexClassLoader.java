package Multithreading;

class test5 extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getContextClassLoader());
	}
}

public class GetcontexClassLoader {

	public static void main(String[] args) {
		test5 t1 = new test5();
		t1.start();

	}

}
