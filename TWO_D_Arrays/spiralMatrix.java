package TWO_D_Arrays;
import java.util.*;
public class spiralMatrix {
    public static void spiralMatrix(int matrix[]){
        int startingRow=0;
        int startingColumn=0;
        int endingRow=matrix.length-1;
        int  endingColumn=matrix.length-1;
        while(startingRow <= endingRow && startingColumn <= endingColumn){
            // top side
            for(int j=startingColumn; j<=endingColumn; j++){
                System.out.println(matrix[startingRow]);

            }
        }
    }
}
