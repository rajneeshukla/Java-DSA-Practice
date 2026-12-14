package DPFIVE;
import java.util.*;
public class WidlcardMatching 
{
    public static boolean wildCard(String s, String p)
    {
        int n = s.length();
        int m = p.length();
        boolean dp[][] = new boolean[n+1][m+1];
        
        dp[0][0] =true; // initalize;

        for(int i=1; i<n+1; i++)// patter = " "
        {
            dp[i][0] = false;
        }

        for(int j=1; j<m+1; j++)// s = " "
        {
            if(p.charAt(j-1) == '*')
            {
                dp[0][j] = dp[0][j-1];
            }
        }

        for(int i =1; i<n+1; i++)
        {
            for(int j=1; j<m+1; j++)
            {
                if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?')
                {
                    dp[i][j] = dp[i-1][j-1];
                }
                else if(p.charAt(j-1) == '*')
                {
                    dp[i][j] = dp[i-1][j] || dp[i][j-1];
                }
                else
                {
                    dp[i][j] = false;
                }
            }
        }
        return dp[n][m]; //string -> n,pattern -> m
    }
    public static void main(String args[])
    {
        String s = "aa";
        String p = "*";
        System.out.println(wildCard(s,p));
    }
}
