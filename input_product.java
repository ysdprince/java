import java.util.Scanner;
public class input_product{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Your first number: ");
        int a=sc.nextInt();
        System.out.print("enter your second number: ");
        int b=sc.nextInt();
        int product =a*b;
        System.out.println("The Product of "+ (a) + "*" + (b) + " = " + (product));
    }
}