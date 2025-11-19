package h1;

import java.util.Arrays;

public class H1_main {
    public static void main(String[] args) {
        int[] myArray = {5, 6, 7, 10};

        int laenge = myArray.length;

        for (int i = 0; i < (laenge / 2); i++) {
            int temp = myArray[i];
            myArray[i] = myArray[laenge - 1 - i];
            myArray[laenge - 1 - i] = temp;
        }

        System.out.println(Arrays.toString(myArray));
    }
}