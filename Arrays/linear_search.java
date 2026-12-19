package Arrays;
import java.util.*;
public class linear_search{
    public static int linear_search(int arrays[],int key){
    for(int i=1; i<arrays.length;i++){
        if(arrays[i]==key){
            return i;
        }
    }
    return -1;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arrays[]={2,4,6,8,10,12};
        System.out.print("Enter element to search: ");
        int key=sc.nextInt();
        int index=linear_search(arrays,key);
        if(index == -1){
            System.out.println("The Searching key is not found... ");
        }else{
            System.out.println("The Searching key if founded on index : " + index);
        }
    }
}



// string menu[]={" Dosa " , " Chole bhature " , " Momos "}
