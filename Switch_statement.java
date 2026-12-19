// calculator using switch statement 
import java.util.*;
public class Switch_statement{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Your number: ");
        int a=sc.nextInt();
        System.out.print("Now enter Your another number: ");
        int b=sc.nextInt();
        System.out.print("Enter Your operator like   ( + , - , * , % , /): ");
        char operator=sc.next().charAt(0);
        switch(operator){
            case'+':System.out.println(a+b);
            break;
            case'-':System.out.println(a-b);
            break;
            case'*':System.out.println(a*b);
            break;
            case'%':System.out.println(a%b);
            break;
            case'/':System.out.println(a/b);
            break;
            default:System.out.println("Enter correct operator: ");
        }

    }
}