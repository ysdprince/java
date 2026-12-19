package Arrays;
import java.util.*;
public class max_subarrays {
    public static void max_subarrays(int num[]){
        int currentSum=0;
        int maxSum=Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            int start=i;
            for(int j=i; j<num.length; j++){
                int end=j;
                currentSum=0;
                for(int k=start;k<=end;k++){
                    currentSum += num[k];  
                    
                }
                System.out.print(currentSum + " ");
                if(maxSum < currentSum){
                    maxSum=currentSum;
                    
                }
                System.out.println();
            }
        }
        System.out.println("max sum: "+ maxSum);
    }
    public static void main(String args[]){
        int num[]={2,4,6,8,10};
        max_subarrays(num);
    }
}
