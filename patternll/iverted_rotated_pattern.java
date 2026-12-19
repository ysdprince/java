package patternll;
import java.util.*;
public class iverted_rotated_pattern{
    public static void iverted_rotated_pattern(int n){
        for(int i=1; i<=n; i++){
            // space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // *
            for(int h=1;h<=i;h++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        iverted_rotated_pattern(4);
    }
}