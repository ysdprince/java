import java.util.*;
public class check_if_a_number_is_prime_or_not_optimized{
    public static boolean isPrime(int n){
        // corner cases for 2
        if(n==2){
            return true;
        }
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your number: ");
        int a=sc.nextInt();
        System.out.println(isPrime(a));

    }
}
