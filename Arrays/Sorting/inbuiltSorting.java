package Arrays.Sorting;
import java.util.*;
public class inbuiltSorting {
    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        // ascending order
        Arrays.sort(arr);
        System.out.println("sorted arrays");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
            if(i<arr.length-1){
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println();
        System.out.println();

        // ascending order using index number
        int ex[] = {5, 4, 1, 3, 2};
        System.out.println("Sorted array index no. 0 to 4 ");
        Arrays.sort(ex,0,4);
        for(int i=0; i<ex.length; i++){
            System.out.print(ex[i]);
            if(i<ex.length-1){
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println();
        System.out.println();

        // descending order
        Integer etc[] = {5, 4, 1, 3, 2};
        System.out.println("Sorted array in descending order ");
        Arrays.sort(etc,Collections.reverseOrder());
        for(int i=0; i<etc.length; i++){
            System.out.print(etc[i]);
            if(i<etc.length-1){
                System.out.print(" , ");
            }
        }

        System.out.println();
        System.out.println();
        System.out.println();


        // descending order using index no..

        Integer etct[] = {5, 4, 1, 3, 2};
        System.out.println("Sorted array in descending order index no. 2 to 4 ");
        Arrays.sort(etct,2,4,Collections.reverseOrder());
        for(int i=0; i<etct.length; i++){
            System.out.print(etct[i]);
            if(i<etct.length-1){
                System.out.print(" , ");
            }
        }



        
    }
}
