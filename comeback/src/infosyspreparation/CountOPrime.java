package infosyspreparation;

public class CountOPrime {

	public static void main(String[] args) {

		int result = countPrimes(56);
		System.out.println(result);
	}

		public static int countPrimes(int n) {
			int count = 0;

			if (n <= 1) {
				return count;
			}
			for (int i = 2; i < n; i++) {
				boolean status = true;
				for (int j = 2; j < i; j++) {
					if (i % j == 0) {
						status = false;
						break;
					}
				}
				if (status) {
					count++;
				}
			}

			return count;
		}
	}


