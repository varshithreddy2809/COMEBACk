package infosyspreparation;

public class KthArrayRotation {

	public static void main(String[] args) {
		int k = 3;
		int[] array = { 3,5,2,6,8,3,23,1,3};
		for (int a : array) {
			System.out.print(a + " ");
		}
		System.out.println();
		rotateArray(array);
		rotateLeft(array, k - 1);
		rotateRight(array, k);
		for (int a : array) {
			System.out.print(a + " ");
		}

	}

	public static void rotateRight(int[] array, int k) {
		int left = k;
		int right = array.length - 1;

		while (left < right) {
			int temp = array[left];
			array[left] = array[right];
			array[right] = temp;
			left++;
			right--;
		}

	}

	public static void rotateLeft(int[] array, int k) {
		int left = 0;
		int right = k;

		while (left < right) {
			int temp = array[left];
			array[left] = array[right];
			array[right] = temp;
			left++;
			right--;
		}

	}

	public static void rotateArray(int[] array) {

		int left = 0;
		int right = array.length - 1;

		while (left < right) {
			int temp = array[left];
			array[left] = array[right];
			array[right] = temp;
			left++;
			right--;
		}

	}
}