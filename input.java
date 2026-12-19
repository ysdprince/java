import java.util.*;
public class input{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your string: ");
        String name= sc.nextLine();
        System.out.println(name);
        // integer
        System.out.print("Enter your number: ");
        int num=sc.nextInt();
        System.out.println(num);
        // float
        System.out.print("Enter your float number: ");
        float price=sc.nextFloat();
        System.out.println(price);
    }
}