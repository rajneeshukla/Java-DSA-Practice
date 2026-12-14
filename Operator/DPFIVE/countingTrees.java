package DPFIVE;
import java.util.*;
public class countingTrees 
{
    public static int countBST(int n)
    {
        int dp[] = new int[n+1];
        dp[0] = 1; 
        dp[1] = 1;

        for(int i = 2 ; i < n+1; i++)
        {
            for(int j=0; j<i; j++)
            {
                //int left = dp[j]; we also use left and rigt dp[i]+=left*right; instead of writting the bottom line;
                //int right = dp[i-j-1];
                dp[i] += dp[j] * dp[i-j-1];
            }
        }
        return dp[n];
    }
    public static void main(String args[])
    {
        int n = 3;  
        System.out.println(countBST(n)); 
    }
}
