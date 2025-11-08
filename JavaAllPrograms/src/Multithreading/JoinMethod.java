package Multithreading;

class test4 extends Thread {
	public void run() {
		for (int i = 0; i <= 2; i++) {
			System.out.println(Thread.currentThread().getName());
		}

	}
}

public class JoinMethod {

	public static void main(String[] args) {

		test4 t1 = new test4();
		t1.start();
		try {
			t1.join();
		} catch (Exception e) {
			System.out.println(e);
		}
		test4 t2 = new test4();
		t2.start();
		try {
			t2.join();
		} catch (Exception e) {
			System.out.println(e);
		}
		test4 t3 = new test4();
		t3.start();
	}

}
