package Multithreading;
class test51 extends Thread{
	public void run () {
		System.out.println(Thread.currentThread().getClass());
	}
}
// getclass():= used to find the address of current class
public class getClassMethod {

	public static void main(String[] args) {
		test51 t = new test51();
		t.start();
		

	}

}
