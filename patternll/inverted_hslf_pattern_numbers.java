package patternll;
import java.util.*;
public class inverted_hslf_pattern_numbers{
    public static void inverted_hslf_pattern_numbers(int n){
        for(int i=1; i<=n; i++){
            // space
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        inverted_hslf_pattern_numbers(5);
    }
}