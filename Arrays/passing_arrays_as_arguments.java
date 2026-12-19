package Arrays;
import java.util.Scanner;
public class passing_arrays_as_arguments {
    public static void update(int marks[],int nonchangable){
        nonchangable=10;
        for(int i=0; i<marks.length; i++){
            marks[i]=marks[i]+1;
        }
    }
   public static void main(String args[]){
    int marks[]={97,78,99};
    int nonchangable=5;
    update(marks,nonchangable);
    System.out.println(nonchangable);
    // print marks
    for(int i=0; i<marks.length; i++){
        System.out.print(marks[i] + " ");
    }
    System.out.println();

   } 
}
