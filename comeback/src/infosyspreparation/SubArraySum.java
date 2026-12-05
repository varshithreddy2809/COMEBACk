
package infosyspreparation;

public class SubArraySum {

    public static void main(String[] args) {

        int[] array = {1, 2, 1, 2, 1};
        int k = 3;

        int count = 0;

        for (int i = 0; i < array.length; i++) {

            int sum = 0;

            for (int j = i; j < array.length; j++) {

                sum = sum + array[j];

                if (sum == k) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
