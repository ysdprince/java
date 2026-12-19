package Arrays;
import java.util.*;
public class Find_largest {
    public static int Find_largest(int num[]){
        int largest=Integer.MIN_VALUE; // -infinity value
        int smallest=Integer.MAX_VALUE; // +infinity value
        for(int i=0;i<num.length;i++){
            if(largest<num[i]){
                largest=num[i];
            }else if(smallest>num[i]){
                smallest=num[i];
            }
        }
        System.out.println("The smallest value is: "+ smallest);
        return largest;
    }
    public static void main(String args[]){
        int num[]={1,2,6,3,5};
        System.out.println("Largest value is: " + Find_largest(num));
    }
}
