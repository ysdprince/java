package Arrays;
public class kadanes{
    public static void kadanes(int num[]){
        int maxSum=Integer.MIN_VALUE;
        int currentSum=0;
        for (int i=0; i<num.length; i++){
            currentSum=currentSum+num[i];
            if(currentSum<0){
                currentSum=0;
            }
            maxSum=Math.max(currentSum,maxSum);
        }
        System.out.println("our max array sum is = " + maxSum );
    }
    public static void main(String args[]){
         int  num[]={-2,-3,4,-1,-2,1,5,-3};
        //int num[]={2,3,4,5,5,6};
        kadanes(num);
    }
}

