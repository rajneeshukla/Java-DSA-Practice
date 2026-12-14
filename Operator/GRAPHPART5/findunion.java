package GRAPHPART5;

public class findunion 
{
    static int n= 7; 
    static int par[] = new int[n];
    static int rank[] = new int[n];
    public static void init()
    {
        for(int i =0;i<n; i++)
        {
            par[i] = i;
        }
    }
    public static int find(int x)
    {
        if(x==par[x])
        {
            return x; 
        }
        return par[x] = find(par[x]);// here we call again again our par we store our ancestore means grandfather the highest par ;
        
    }
    public static void union(int a,int b)
    {
        int parA = find(a);
        int parB = find(b);

        if(rank[parA] == rank[parB])
        {
            par[parB] = parA;
            rank[parB]++;

        }else if(rank[parA] < rank[parB])

        {
           par[parA] = parB;
        }
    }
    public static void main(String args[])
    {init();
      System.out.println(find(3));
      union(1,3);
      System.out.println(find(3));
    }

}
