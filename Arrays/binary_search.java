package Arrays;
import java.util.*;
public class binary_search {
    public static int binary_search(int num[],int key){
        int start=0, end=num.length -1;
        while(start<=end){
            int mid= (start+end)/2;
            if(num[mid]==key){
                return mid;
            }else if(num[mid]<key){
                start=mid+1;
            }else{
                end=mid-1;
            }

        }
        return -1;
    }
    public static void main(String args[]){
        int num[]={2,4,6,8,10,12,14};
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the key to Search using Binary Search: ");
        int key=sc.nextInt();
        int index=binary_search(num, key);
        if(index == -1){
            System.out.println("Sorry your Key is not found");
        }else{
            System.out.println("your key is founded on index : " + index);
        }
    }
}
