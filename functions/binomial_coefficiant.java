import java.util.*;
public class binomial_coefficiant{
    public static int factorail(int n){
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        return fact;
    }
    public static int binomial_coff(int n, int r){
        int fact_n=factorail(n);
        int fact_r=factorail(r);
        int factn_m_r=factorail(n-r);
        int Total_binomial_coefficiant=fact_n/(fact_r*factn_m_r);
        return Total_binomial_coefficiant;
    }
    public static void main(String args[]){
         System.out.println("binomial coefficiant ---> " + binomial_coff(5,2));
        // System.out.println("binomial coefficiant ---> " + binomial_coff(5,2));
        //System.out.println(binomial_coff(5, 2));
        //int bmc=binomial_coff(5,2);
       //System.out.println(bmc);

    }


}