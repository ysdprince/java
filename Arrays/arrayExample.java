package Arrays;
import java.util.*;
public class arrayExample {
    public static void main(String args[]){
        int marks[]= new int[50];
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter Mathematics marks: ");
        marks[0]=sc.nextInt();
        System.out.print("Enter Physics marks: ");
        marks[1]=sc.nextInt();
        System.out.print("Enter Chemistry marks: ");
        marks[2]=sc.nextInt();
        System.out.println();
        System.out.println("Your Mathematics marks: " + marks[0] );
        System.out.println("Your Physics marks: " + marks[1] );
        System.out.println("Your Chemistry marks: " + marks[2] );
        // System.out.println();
        // System.out.println(marks);
        marks[2]=95;
        System.out.println("Your Physics marks is updated: " + marks[1] );
        double percentage = (marks[0] + marks[1] + marks[2]) / 3.0;
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("length of array is : " + marks.length);

    }
}
