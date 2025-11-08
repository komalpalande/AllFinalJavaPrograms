package Multithreading;

class test10 extends Thread {
	public void run() {
		for (int i = 1; i < 3; i++) {
			// it is use to priority of current thread
			System.out.println(Thread.currentThread().getPriority());

		}
	}
}

public class Priority {

	public static void main(String[] args) {
		// it is use to set priority (1 to 10)
		// Thread.currentThread().setPriority(6);
		// it is use to priority of current thread
		System.out.println("Main " + Thread.currentThread().getPriority());

		test10 t = new test10();
		Thread.currentThread().setPriority(3);
		t.start();

		test10 tt = new test10();
		tt.start();
		tt.setPriority(Thread.MIN_PRIORITY);

	}

}
