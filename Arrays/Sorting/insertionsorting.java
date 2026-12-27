package Arrays.Sorting;
import java.util.*;
public class insertionsorting {
    public static void insertionsor(int arr[]){
        for(int i=1; i<arr.length; i++){
            int curr=arr[i];
            int prev=i-1;
            // finding out current position to insert
            while(prev >=0 && arr[prev] > curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            // insertion 
            arr[prev+1]=curr;

        }
    }
}
