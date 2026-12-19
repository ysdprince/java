import java.util.*;
public class odd_even{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number for checking odd or even: ");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Even");
        }else{
            System.out.println("odd");
        }
    }
}
