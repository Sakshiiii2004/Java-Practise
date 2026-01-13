package Basics.Besant;
import java.util.Scanner;

    public class MinInLastColumn {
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

            int min = matrix[0][cols - 1]; // first element of last column

            for (int i = 1; i < rows; i++) {
                if (matrix[i][cols - 1] < min) {
                    min = matrix[i][cols - 1];
                }
            }

            System.out.println("Minimum value in last column: " + min);

            sc.close();
        }
    }

