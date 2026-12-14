package DPSIX;

public class MinPartition 
{
    public static int minDifference(int arr[])
    {
        int n = arr.length;
        int sum = 0; 
        for(int i=0; i<arr.length; i++)
        {
            sum += arr[i];
        }

        // W= sum/2;
        int W = sum/2;

        int dp[][] = new int[n+1][W+1];
        // we skip intialization step but if you want to write it so just write the code ;
        //bottom up
        for(int i=1; i<n+1; i++)
        {
            for(int j=1; j<W+1; j++)
            {
                if(arr[i-1] <= j)// this is our valid condition where we check can this element we collect in our bag or not;
                {
                    dp[i][j] = Math.max(arr[i-1] + dp[i-1][j-arr[i-1]], dp[i-1][j]);
                }
                else
                {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        int sum1 = dp[n][W];
        int sum2 = sum - sum1;
        return Math.abs(sum1 - sum2);
    }
    public static void main(String args[])
    {
        int nums[] = {1,6,11,5};
        System.out.println(minDifference(nums));
    }
}
