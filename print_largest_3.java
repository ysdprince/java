import java.util.*;
public class print_largest_3{
    public static void main(String args[]){
        int a=1;
        int b=3;
        int c=6;
        if(a>=b && a>=c){
            System.out.println("A is largest value");
        }else if(b>=c){
            System.out.println("B is largest value");
        }else{
            System.out.println("C is largest value");
        }
    }
}