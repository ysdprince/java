import java.util.*;
public class Decimal_To_Binary{
    public static void decToBin(int n){
        int mynum=n;
        int binum=0;
        int pow=0;
        while(n>0){
            int remi=n%2;
            binum=binum+(remi*(int)Math.pow(10,pow));
            pow++;
            n=n/2;
        }
        System.out.println("binary from of " + mynum + " = " + binum );
    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter your Decimal Number: ");
        int n=sc.nextInt();
        decToBin(n);

    }
}