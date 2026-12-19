import java.util.*;
public class inputSum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number:");
        int a=sc.nextInt();
        System.out.print("Enter your numbe again: ");
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println("Your total sum is: "+(a)+"+"+(b)+"="+(sum));
    }
}