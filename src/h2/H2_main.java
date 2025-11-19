package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int n = 299;
        int digits = 0;
        int[] a = {0, 0, 0, 0, 0, 0, 0, 0, 0};

        if (n == 0) {
            digits = 1;
            a[8] = 0;
        } else {
            int tempN = n;
            int index = 8;

            while (tempN > 0) {
                a[index] = tempN % 10;
                tempN /= 10;
                digits++;
                index--;
            }
        }

        System.out.println("Die Zahl n ist: " + n);
        System.out.println("Anzahl der Ziffern (digits): " + digits);
        System.out.println("Array a: " + Arrays.toString(a));
    }
}
