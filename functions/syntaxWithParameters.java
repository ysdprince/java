import java.util.*;
public class syntaxWithParameters{
    public static int calculatesum(int num1, int num2){
        int sum=num1+ num2;
        return sum;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your first number: ");
        int a=sc.nextInt();
        System.out.print("Enter your second number: ");
        int b=sc.nextInt();
        int sum=calculatesum(a,b);
        System.out.println("SUm is: "+sum);
    }
}