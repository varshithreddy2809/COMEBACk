package multithreading;

class Audio extends Thread{
	
	@Override
	public void run() {
		System.out.println("Audio Started");
		for(int i =0;i<49;i++) {
			System.out.println("Audio "  +i);
		}
		System.out.println("Audio ended");

	}
	
	
	
	
}

class Video extends Thread{
	
	@Override
	public void run() {
		System.out.println("Video Started");
		for(int i =50;i<99;i++) {
			System.out.println("Video "+i);
			Thread.yield();

		}
		System.out.println("Video Started");
	}
}

class Frames extends Thread{
	
	@Override
	public void run() {
		System.out.println("Frames Started");
		for(int i=100;i<151;i++){
			System.out.println("Frames " + i);
		}
		System.out.println("Frames ended");

	}
	
}

public class YeildMethod {

	public static void main(String[] args) {

		Video v = new Video();
		Audio a = new Audio();
		Frames f = new Frames();
		
		v.start();
		a.start();
		f.start();
		
	}

}
