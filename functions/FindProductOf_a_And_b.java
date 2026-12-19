import java.util.*;
public class FindProductOf_a_And_b{
    public static int  multiplication(int a, int b){
        int product=a*b;
        return product;
    }
    public static void main(String args[]){
        int num1=2;
        int num2=3;
        int prod=multiplication(num1,num2);
        System.out.println("The product of a & b is:  "+prod);
    }
}