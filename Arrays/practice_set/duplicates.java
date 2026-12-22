// Question 1: Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

// Example 1:
// Input: nums = [1, 2, 3, 1]
// Output: true

// Example 2:
// Input: nums = [1, 2, 3, 4]
// Output: false

// Example 3:
// Input: nums = [1, 1, 1, 3, 3, 4, 3, 2, 4, 2]
// Output: true

// Constraints:
// - 1 <= nums.length <= 10^5
// - -10^9 <= nums[i] <= 10^9

package Arrays.practice_set;
import java.util.*;
public class duplicates {
    public static boolean duplicates(int n[]){
        for(int i=0; i<n.length; i++){
            for(int j=i+1; j<n.length; j++){
                if(n[i]==n[j]){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){
        int n[]={1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        if(duplicates(n)==true){
            System.out.println("True");
        }else{
            System.out.println("False");
        }

    }
}
