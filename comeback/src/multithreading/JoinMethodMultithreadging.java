
package multithreading;

class Audioo extends Thread {

	@Override
	public void run() {
		System.out.println("Audio Started");
		for (int i = 0; i < 49; i++) {
			System.out.println("Audio " + i);
		}
		System.out.println("Audio ended");

	}

}

class Videoo extends Thread {

	@Override
	public void run() {
		System.out.println("Video Started");
		for (int i = 50; i < 99; i++) {
			System.out.println("Video " + i);

		}
		System.out.println("Video Started");
	}
}

class Frame extends Thread {

	Audioo a;

	Frame(Audioo a) {
		this.a = a;
	}

	@Override
	public void run() {
		System.out.println("Frames Started");
		for (int i = 100; i < 151; i++) {

			if (i == 125) {
				try {
					a.join();
				} catch (InterruptedException e) {

					e.printStackTrace();
				}
			}
			System.out.println("Frames " + i);

		}

		System.out.println("Frames ended");

	}

}

public class JoinMethodMultithreadging {

	public static void main(String[] args) {

		Videoo v = new Videoo();
		Audioo a = new Audioo();
		Frame f = new Frame(a);

		v.start();
		a.start();
		f.start();

	}

}
