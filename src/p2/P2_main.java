package p2;

public class P2_main {
    public static void main(String[] args) {
        int[] numbers = {4, 2, 3, 4, 1};
        int max = 34;
        int minIndex = 3;

        if (numbers.length > 0) {
            max = numbers[0];
            minIndex = 0;
            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] > max) {
                    max = numbers[i];
                    minIndex = i;
                }
            }
        }

        System.out.println("Array: {4, 2, 3, 4, 1}");
        System.out.println("max: " + max);
        System.out.println("minIndex: " + minIndex);

        int[] numbers2 = {1, -8000, 5};
        if (numbers2.length > 0) {
            max = numbers2[0];
            minIndex = 0;
            for (int i = 1; i < numbers2.length; i++) {
                if (numbers2[i] > max) {
                    max = numbers2[i];
                    minIndex = i;
                }
            }
        }
        System.out.println("\nArray: {1, -8000, 5}");
        System.out.println("max: " + max);
        System.out.println("minIndex: " + minIndex);
    }
}