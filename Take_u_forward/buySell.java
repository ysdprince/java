//  50. Best time to buy and sell stock
// Given an array arr of n integers, where arr[i] represents price of the stock on the ith day. Determine the maximum profit achievable by buying and selling the stock at most once. 

// The stock should be purchased before selling it, and both actions cannot occur on the same day.

// Example 1:
// Input: arr = [10, 7, 5, 8, 11, 9]

// Output: 6

// Explanation: Buy on day 3 (price = 5) and sell on day 5 (price = 11), profit = 11 - 5 = 6.

// Example 2:
// Input: arr = [5, 4, 3, 2, 1]

// Output: 0

// Explanation: In this case, no transactions are made. Therefore, the maximum profit remains 0.

// Now Your Turn!
// Pick the correct output for the given input
// Input: arr = [3, 8, 1, 4, 6, 2]


// 7

// 5

// 3

// 6
// Still unsure what the problem is asking ?

// Let’s go through a few more examples, step by step, to make it clearer.

// Constraints:
// 1 <= n<= 105
// 0 <= arr[i] <= 106
// Advertisements


// Hints
// Hint 1
// Hint 2
// "A more optimal O(n) solution involves a single traversal with two variables: min_price: Tracks the lowest price seen so far. max_profit: Tracks the highest profit achievable at each step."
// Frequently Occurring Doubts
// Can we use a two-pointer approach to solve this problem?
// A two-pointer approach isn’t suitable here since we must track the minimum price seen so far rather than maintaining a left and right pointer comparison. A single pass with tracking variables is more efficient.
// How does this solution differ from the case where multiple transactions are allowed?
// Interview Follow-up Questions
// How would the approach change if we were allowed at most two transactions?
// Can this problem be solved using a sliding window or queue?
// Fun Facts
// Fun Fact 1
// Fun Fact 2
// The same pattern helps analyze historical price data, estimate missed gains, and compare investment opportunities where only one trade is allowed.


package Take_u_forward;
class Solution {
    public int stockBuySell(int arr[],int n) {
        int maxprice=0;
        int buyprice=Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(buyprice<arr[i]){
                int profit= arr[i] - buyprice;
                maxprice=Math.max(profit,maxprice);
            }else{
                buyprice=arr[i];
            }
        }
       return maxprice;
    }
}
