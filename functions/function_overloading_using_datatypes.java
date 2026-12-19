import java.util.*;
public class function_overloading_using_datatypes{
    public static int sum(int a, int b){
        return a+b;
    }
    public static float sum(float a, float b){
        return a+b;
    }
    public static void main(String args[]){
        System.out.println("int value --> " + sum(5,3));
        System.out.println("float value --> " + sum(3.2f,4.8f));

    }
}