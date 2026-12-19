/*  
 Write a Java method to compute the average of three numbers..
  */
package practice;
import java.util.*;
public class average_of_ThreeNum{
    public static int avg(int a,int b,int c){
        int avg=(a+b+c)/3;
        return avg;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your 1st Number: ");
        int a=sc.nextInt();
        System.out.print("Enter your 2nd Number: ");
        int b=sc.nextInt();
        System.out.print("Enter your 3rd Number: ");
        int c=sc.nextInt();
        System.out.println("The average of three number  is " + " = "+ avg(a,b,c));
    }
}