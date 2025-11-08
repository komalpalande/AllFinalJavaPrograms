package Multithreading;

import java.util.Iterator;

class test6 extends Thread {
	public void run() {
		try {
			
		for (int i = 1; i <= 3; i++) {
			Thread.sleep(3000);
			System.out.println(Thread.currentThread().getName());
			System.out.println(Thread.currentThread().isInterrupted());
//			isInterrupted():=use to know that the given thread is Interrupted or not
			
		}}
	catch(Exception e)

	{
		System.out.println("Exception is Ocuured.........");
	}

}
}
public class TrycatchInMultiThreading {

	public static void main(String[] args) {
		test6 t = new test6();
		t.start();
		t.interrupt();
		test6 tt = new test6();
		tt.start();

	}

}
