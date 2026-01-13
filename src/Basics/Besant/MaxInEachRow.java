package Basics.Besant;
import java.util.Scanner;

    public class MaxInEachRow {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of rows: ");
            int rows = sc.nextInt();

            System.out.print("Enter number of columns: ");
            int cols = sc.nextInt();

            int[][] matrix = new int[rows][cols];

            System.out.println("Enter matrix elements:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = sc.nextInt();
                }
            }

            System.out.println("Maximum value in each row:");
            for (int i = 0; i < rows; i++) {
                int max = matrix[i][0]; // assume first element is max

                for (int j = 1; j < cols; j++) {
                    if (matrix[i][j] > max) {
                        max = matrix[i][j];
                    }
                }

                System.out.println("Row " + (i + 1) + ": " + max);
            }

            sc.close();
        }
    }

