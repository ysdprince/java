import java.lang.*;
import java.util.Scanner;
public class Binary_To_Decimal{
    public static void binToDec(int biNum){
        int binaryNum=biNum;
        int decNum=0;
        int pow=0;
        while(binaryNum>0){
            int lastDigit=binaryNum%10;
            decNum= decNum + (lastDigit*(int)Math.pow(2,pow));
            pow++;
            binaryNum=binaryNum/10;
        }
        System.out.println("Decimal of "+biNum+ " = " +decNum );
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your Binary number: ");
        int n=sc.nextInt();
        binToDec(n);
    }
}