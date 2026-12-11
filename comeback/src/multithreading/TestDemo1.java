package multithreading;

class PrintsNumbers extends Thread {

	public void run() {
		System.out.println("PrintsNumbers Started");
		for (int i = 0; i <= 10; i++) {
			System.out.println(i);
		}
		System.out.println("PrintsNumbers ended");

	}
}

class PrintAlphabets extends Thread {
	public void run() {
		System.out.println("Aplhates Started");
		for (int i = 65; i <= 90; i++) {
			System.out.println((char) i);
		}
		System.out.println("Aplhates ended");

	}

}

public class TestDemo1 extends Thread {

	public static void main(String[] args) {

		PrintAlphabets p = new PrintAlphabets();
		PrintsNumbers a = new PrintsNumbers();
		p.start();
		a.start();

	}

}
