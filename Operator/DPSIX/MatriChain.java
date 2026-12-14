package DPSIX;
import java.util.*;
public class MatriChain 
{
    public static int mcm(int arr[], int i, int j)
    {
        if(i == j)
        {
            return 0;// this is my single matrix case where our matrix becomes single;
        }

        int ans = Integer.MAX_VALUE;
        for(int k=i; k<=j-1; k++)
        {
            int cost1 = mcm(arr, i, k);//A1....Ak from a1 to ak all matrix multiply const 
            int cost2 = mcm(arr, k+1, j);// Ai+1....Aj => arr[k] cross arr[j]
            int cost3 = arr[i-1] * arr[k] * arr[j];
            int finalCost = cost1 + cost2 + cost3;
            ans = Math.min(ans, finalCost);
        }
        return ans; // mincost return as my final answer; we also give him mincost name ;
    }

    public static int memoization(int arr[], int i , int j,int dp[][])
    {
        if( i==j )
        {
            return 0;
        }

        if(dp[i][j] != -1)
        {
            return dp[i][j];
        }

        int ans = Integer.MAX_VALUE;
        for( int k = i; k<=j-1; k++)
        {
            int cost1 = memoization(arr, i, k, dp);
            int cost2 = memoization(arr, k+1, j, dp);
            int cost3 = arr[i-1] * arr[k] * arr[j];
            ans = Math.min(ans, cost1 + cost2 + cost3);


        }

        return dp[i][j] = ans;
    }
    public static void main(String args[])
    {
        int arr[] = {1,2,3,4,3};
        int n = arr.length;
        //System.out.println(mcm(arr, 1, n-1));
        int dp[][] = new int[n][n];
        for(int i=0; i<n; i++)
        {
            Arrays.fill(dp[i],-1);// one d array becomes two d array after add one to one means we fill -1 with row wise not row col wise;
        }
        System.out.println(memoization(arr, 1, n-1, dp));
    }
}
