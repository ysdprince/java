/*  
Question 2 : Write a method named isEven that accepts an int argument. The method
 should return true if the argument is even, or false otherwise. Also write a program to test your
 method. 
 */

package practice;
import java.util.*;
public class isEven{
    public static Boolean isEven(int n){
        if(n%2==0){
            return true;
        }
        return false;
    }
    public static void main(String args[]){
        System.out.print("Enter your number: ");
        Scanner sc=new Scanner (System.in);
        int a=sc.nextInt();
        System.out.println("Given number is Even : " + isEven(a));
    }
}