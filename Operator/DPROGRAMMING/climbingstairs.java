package DPROGRAMMING;
import java.util.*;
public class climbingstairs 
{
    public static int countWays(int n)
    {
        if(n==0)
        {
            return 1;
        }
        if(n < 0 )
        { 
            return 0;
        }
        return  countWays(n-1) + countWays(n-2);

    }
    public  static int memoizationWays(int n , int ways[])
    {
        if(n == 0)
        {
            return 1;
        }
        if(n < 0)
        {
            return 0;
        }
        if(ways[n] != -1)
        {
            return ways[n];
        }
        ways[n] = memoizationWays(n-1,ways) + memoizationWays(n-2,ways);

         return ways[n];
    }
    public static void main(String args[])
    {
        int n = 5;
        int ways[] = new int[n+1];
        Arrays.fill(ways,-1);
        System.out.println(memoizationWays(  n, ways));
    
    }
}
