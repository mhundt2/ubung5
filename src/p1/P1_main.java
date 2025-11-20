package p1;

public class P1_main {
    public static void main(String[] args) {
        int x = 0;
        while (x <= 10) {
            x = x + 1;
            System.out.println(x);
        }

        for (int y = 0; y <= 10; y++) {
            System.out.println(y + 1);
        }

        int z = 0;
        do {
            z = z + 1;
            System.out.println(z);
        } while (z <= 10);

    }
}

