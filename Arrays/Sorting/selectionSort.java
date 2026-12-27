package Sorting;
import java.util.*;
public class selectionSort {
    public static void selectionSort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            int minpos=i;
            for(int j=i+1; j<arr.length; j++){
            if(arr[minpos]>arr[j]){
                minpos=j;
            }
        }
        // swapping 
        int temp=arr[minpos];
        arr[minpos]=arr[i];
        arr[i]=temp;
    }
 }
 public static void printselectionSort(int arr[]){
    for(int i=0; i<arr.length;i++){
        System.out.print(arr[i] + " ");
    }
    System.out.println();
    System.out.println("given Array is Sorted by using insertion Sort");
    System.out.println(); 
 }
 public static void main(String args[]){
    int arr[]={5,4,1,3,2};
    selectionSort(arr);
    printselectionSort(arr);
 }
}

