package Arrays.Sorting;
import java.util.*;
public class countingSorting{
    public static void countingSorting(int arr[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            largest=Math.max(largest, i);
        }
        int count[]=new int[largest+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }
        // Sorting
        int j=0;
        for(int i=0; i<arr.length; i++){
            while(count[i]>0){
                arr[j]=i;
                j++;
                count[i]--;
            }
        }
    }
    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
            if(i>arr.length-1){
                System.out.print(",");
            }
        }
    }
    public static void main(String args[]){
        int arr[]={1,4,1,3,2,4,3,7};
        countingSorting(arr);
        printarr(arr);
    }
}