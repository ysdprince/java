package Arrays;
import java.util.*;
public class reverse_array {
    public static void reverse_array(int num[]){
        int first=0 , last=num.length-1;
        while(first < last){
            int temp=num[last];
            num[last]=num[first];
            num[first]=temp;
            first++;
            last--;
        }
        //System.out.println(num);
    }
    public static void main(String args[]){
        int num[]={2,4,6,8,10};
        reverse_array(num);
        for (int i=0; i<num.length; i++){
            System.out.print(num[i] + " ");
        }
    }
}
