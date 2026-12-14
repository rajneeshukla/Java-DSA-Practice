package DPTWO;
import java.util.*;
public class Tabulation 
{
    public static void print(int dp[][])
        {
            for(int i = 0; i<dp.length; i++)
            {
                for(int j=0; j<dp[0].length; j++)
                {
                    System.out.print(dp[i][j]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    
    public static int Tabulation(int val[], int wt[], int W)
    {
        int n = val.length;
        int dp[][] = new int[n+1][W+1];
        for(int i = 0; i<dp.length; i++)// this loop for row ind fill with 0 value; and other loop for fill col ind with 0;
        {
            dp[i][0] = 0;
        }
        for(int j = 0; j<dp[0].length; j++)
        {
            dp[0][j] = 0;
        }

        for(int  i = 1; i< n+1; i++)
        {
            for(int j = 1; j< W+1 ; j++)
            {
                int v = val[i-1];//ith item val;
                int w = wt[i-1];// ith item weigth ;
                if(w<=j)//valid
                {
                    int incProfit = v+ dp[i-1][j-w];// include;
                    int excProfit = dp[i-1][j];//exclude;

                    dp[i][j] = Math.max(incProfit, excProfit);
                }else
                {
                    int excProfit = dp[i-1][j];
                    dp[i][j] = excProfit;
                }
                
            }
        }
        return dp[n][W];
    }
    public static void main(String args[])
    {
       int val[] = { 15,14, 10, 45, 30};
       int wt[] = {2,5,1,3,4};
       int W = 7;
       int dp[][] = new int[val.length+1][W+1];
       for(int i = 0; i<dp.length; i++)
       {
        for(int j = 0; j<dp[0].length; j++)
        {
            dp[i][j] = -1;
        }
       }
       System.out.println(Tabulation(val, wt, W));
    }
}
