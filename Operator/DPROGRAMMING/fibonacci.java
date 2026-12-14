package DPROGRAMMING;// this is also code of memoization means we go from top to down and use recursion with some storage 
// like an array;

public class fibonacci // now our tc is linear so we come from exponential to linear time complexity;
{
    public static int fib(int n, int f[])// by default java make a array who store 0 so we fill
    // that space by recursive calls;
    {
        if(n==0 || n==1)
        {
            return n;
        }
        if(f[n] != 0)
        {
            // means our fib of n already calculated;
            return f[n];// another we return n from f array and else if not store then we call recursice call;
        }
        f[n] =  fib(n-1,f) + fib(n-2,f);
        return f[n];
    }
    // tabulation of fibonacci;
    public static int fibTabulation(int n)
    {
        int dp[] = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i =2; i<=n ; i++)
        {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
   public static void main(String args[])
   {
    int n =5; 
    int f[] = new int[n+1];// because we start our fib from 0 so that why n+1;
    System.out.println(fib(n,f));// we pass this f array as a parameter;
    System.out.println(fibTabulation(n));
   }   
}
