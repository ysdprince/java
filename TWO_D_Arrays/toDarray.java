package TWO_D_Arrays;

import java.lang.*;
import java.util.Scanner;

public class toDarray {

    public static void printMinMax(int matrix[][]) {
        // for max value
        int max = Integer.MIN_VALUE;
        int maxrow = -1;
        int maxcoloumn = -1;

        // for min value
        int min = Integer.MAX_VALUE;
        int minrow = -1;
        int mincolumn = -1;

        // for calculate max vlaue
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {

                if (max < matrix[i][j]) {
                    max = matrix[i][j];
                    maxrow = i;
                    maxcoloumn = j;
                }
            }
        }

        System.out.println("The max value is: " + max + "founded at index (" + maxrow + "," + maxcoloumn + ")");

        // for caluclate min Value
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (min > matrix[i][j]) {
                    min = matrix[i][j];
                    minrow = i;
                    maxrow = j;
                }
            }

        }
        System.out.println("The min value is: " + min + "founded ata index(" + minrow + "," + mincolumn + ")");
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int matrix[][] = new int[3][3];
        int n = matrix.length;
        int m = matrix[0].length;
        System.out.print("Enter the input of matrix: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println();
        System.out.println();
        System.out.println();

        // print
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
        printMinMax(matrix);
    }
}
