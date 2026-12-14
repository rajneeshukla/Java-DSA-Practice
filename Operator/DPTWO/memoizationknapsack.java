package DPTWO;

public class memoizationknapsack
{
    public static int knapsack(int val[], int wt[], int W, int n, int dp[][])// number of items
    {
        if(W == 0 || n == 0)
        {
            return 0;// meas as an ans we return 0 here;
        }

        if(dp[n][W] != -1)
        {
            return dp[n][W];
        }
        if(wt[n-1]<=W)//valid and here we call for both include and exclude because if condition our run every statement 
        // means one time he call for include and store in ans1 then he call for excuder and store in ans2 then he compare 
        // what is max our includer or our exlude which is maximum we return as our final ans by use Math.max()i
        {
          // include;
          int ans1 = val[n-1] + knapsack(val, wt, W-wt[n-1],n-1, dp );
          //Excluder;
          int ans2 = knapsack(val, wt, W , n-1,dp);
          dp[n][W] = Math.max(ans1, ans2);
          return dp[n][W];

        }else// invalid;
        {
            dp[n][W] = knapsack(val, wt, W, n-1,dp);
            return dp[n][W];
        } 
    }


    public static void main(String args[])
    {
        int val[] = {15,14,10,45,30};
        int wt[] = {2,5,1,3,4};
        int W = 7;
        int dp[][] = new int [val.length+1][W+1];
        for(int i =0; i<dp.length; i++)
        {
           for(int j = 0; j<dp[0].length; j++)
           {
            dp[i][j] = -1;
           }
        }

        System.out.println(knapsack(val, wt , W , val.length ,dp));
    }
 
}
