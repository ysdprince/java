package patternll;
import java.util.*;
public class floyds_triangle_pattern {
    public static void floyds_triangle_pattern(int n){
        int counter=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
        }
            public static void main(String args[]){
            floyds_triangle_pattern(5);
    }
}
