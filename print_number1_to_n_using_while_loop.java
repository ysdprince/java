import java.util.*;
public class print_number1_to_n_using_while_loop{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number to print 1 from your number : ");
        int num=sc.nextInt();
        int count=1;
        while(count<=num){
            System.out.print(count);
            count++;
        }

    }
}