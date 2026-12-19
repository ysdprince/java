package patternll;
import java.util.*;
public class Butterfly_pattern {
    public static void Butterfly_pattern(int n){
        // first half
        for(int i=1; i<=n; i++){
            // print *
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            // print space
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // print *
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // Second half
        for(int i=n; i>=1; i--){
            // print *
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            // print space
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // print *
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();

        }
    }
    public static void main(String args[]){
        Butterfly_pattern(4);
    }
}
