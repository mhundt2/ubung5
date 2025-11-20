package p3;

public class P3_main {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("Ausgabe nach (a):");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j]++;
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        int summe = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                summe += matrix[i][j];
            }
        }

        System.out.println("\nAusgabe nach (b):");
        System.out.println("Summe der Elemente: " + summe);//sdf


        System.out.println("\nAusgabe nach (c):");
        int n = matrix.length;
        int[][] gedrehteMatrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                gedrehteMatrix[j][n - 1 - i] = matrix[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                System.out.print(gedrehteMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    }




