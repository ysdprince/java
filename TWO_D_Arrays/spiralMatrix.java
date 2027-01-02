package TWO_D_Arrays;
import java.util.*;
public class spiralMatrix {
    public static void spiralMatrix(int matrix[][]) {
        int startingRow = 0;
        int startingColumn = 0;
        int endingRow = matrix.length - 1;
        int endingColumn = matrix[0].length - 1;
        while (startingRow <= endingRow && startingColumn <= endingColumn) {
            // top side
            for (int j = startingColumn; j <= endingColumn; j++) {
                System.out.print(matrix[endingColumn][j] + " ");
            }
            // right side
            for (int i = startingRow + 1; i <= endingRow; i++) {
                System.out.print(matrix[i][endingColumn] + " ");
            }
            // bottom
            for (int j = endingColumn - 1; j >= startingColumn; j++) {
                if (startingRow == endingRow) {
                    break;
                }
                System.out.print(matrix[endingColumn][j] + " ");
            }
            // left side
            for (int j = endingColumn - 1; j >= startingColumn; j--) {
                if (startingRow == endingRow) {
                    break;
                }
                System.out.print(matrix[endingRow][j] + " ");
            }
            startingColumn++;
            startingRow++;
            endingColumn--;
            endingRow--;
        }
    }

    /*
     * 
     * for(int j=endingColumn-1; j>=startingColumn; j--){
     * if(startingRow==endingRow){
     * break;
     * }
     * System.out.print(matrix[endingRow][j]+" ");
     * }
     * 
     */

    public static void main(String args[]) {
        int matrix[][] = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };
        spiralMatrix(matrix);
    }
}
