import java.util.*;
public class print_all_prime_in_a_range{
    public static Boolean isPrime(int n){
        if(n==2){
            return true;
        }else if(n==1){
            return false;
        }
        for(int i=2; i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void Range(int n){
        for(int i=2; i<=n; i++){
            if(isPrime(i)){
                // true
                System.out.print(i +" ");
            }
        }
        System.out.println(" ");
    }
    public static void main(String args[]){
        System.out.print("enter a number to prints all prime numbers from 2 up to that number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("all prime number --> ");
        Range(a);

    }
}