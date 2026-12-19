import java.util.*;
public class factorial_func{
    public static int factorail(int n){
        int fac=1;
        for(int i=1; i<=n; i++){
            fac=fac*i;
        }
        return fac;
    }
    public static void main (String args[]){
        System.out.println(factorail(4));
    }
}