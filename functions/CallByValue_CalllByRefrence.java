import java.util.*;
public class CallByValue_CalllByRefrence{
    public static void swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println();
        System.out.println("Call By Value >>>>  ");
        System.out.println("value of a with Function: "+a);
        System.out.println("value of b with Function: "+b);
        System.out.println();

    }
    public static void main(String args[]){
        int a=5;
        int b=6;
        swap(a, b);
        System.out.println("Call By Refrence >>>>  ");
        System.out.println("value of a without Function: "+a);
        System.out.println("value of b without Function: "+b);
    }
}