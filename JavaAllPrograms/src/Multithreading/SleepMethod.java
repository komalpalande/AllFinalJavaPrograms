package Multithreading;

class test3 extends Thread {
	public void run() {
		for (int i = 1; i <= 2; i++) {
			System.out.println(Thread.currentThread().getName());
			try {
				Thread.sleep(3000);
			} catch (Exception e) {
				System.out.println(e);
			}
		}
	}
}

public class SleepMethod {

	public static void main(String[] args) {
		test3 t1 = new test3();
		t1.start();
		test3 t2 = new test3();
		t2.start();

	}

}
