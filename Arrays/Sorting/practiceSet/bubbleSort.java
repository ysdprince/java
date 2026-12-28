package Arrays.Sorting.practiceSet;
import java.util.*;
public class bubbleSort {
    public static void bubbleSort(int arr[]){
        for(int turn=0; turn<arr.length-1; turn++){
            for(int i=0; i<arr.length-1; i++){
                if(arr[i]>arr[i+1]){
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
   }
   public static void print_Bubble_sort(int arr[]){
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]);
        if(i<arr.length-1){
            System.out.print(",");
        }
    }
   }
   public static void main(String args[]){
    int arr[]={3, 6, 2, 1, 8, 7, 4, 5, 3, 1};
    bubbleSort(arr);
    print_Bubble_sort(arr);
   }
}
