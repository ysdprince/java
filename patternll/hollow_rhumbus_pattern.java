package patternll;
import java.util.*;
public class hollow_rhumbus_pattern {
    public static void hollow_rhumbus_pattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
            }
            // hollow pattern
            for (int j=1;j<=n;j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        
    }
    public static void main(String args[]){
        hollow_rhumbus_pattern(5);
    }
}
