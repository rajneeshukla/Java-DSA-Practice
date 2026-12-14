package Operator.GRAPHPART;
import java.util.*;
public class BFS 
{
    public static class Edge
    {
       int src; 
       int dest;
       int weight;


       public Edge(int s, int d, int w)
       {
        this.src = s;
        this.dest = d;
        this.weight = w;

       }
    }

    static void createGraph(ArrayList<Edge> graph[])
    {
       for(int i = 0; i<graph.length;i++)
       {
        graph[i] = new ArrayList<>();
       }

       graph[0].add(new Edge(0,1,1));
       graph[0].add(new Edge(1,2,1));

       graph[1].add(new Edge(1,0,1));
       graph[1].add(new Edge(1,3,1));

       graph[2].add(new Edge(2,0,1));
       graph[2].add(new Edge(2,4,1));


       graph[3].add(new Edge(3,1,1));
       graph[3].add(new Edge(3,4,1));
       graph[3].add(new Edge(3,5,1));

       graph[4].add(new Edge(4,2,1));
       graph[4].add(new Edge(4,3,1));
       graph[4].add(new Edge(4,5,1));
          
       graph[5].add(new Edge(5,3,1));
       graph[5].add(new Edge(5,4,1));   
       graph[5].add(new Edge(5,6,1));  

       graph[5].add(new Edge(6,5,1));  

    }// you also remove the 1 because the graph is unweighted but we here follow the path for write a good programe;\

    public static void bfs(ArrayList<Edge>[] graph)// o(v+e) between vertices and edge the time complexity is which is greater ;
    {
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.length];

        q.add(0); // this is our source you can also choose any source but we her choose 0;

        while(!q.isEmpty())
        {
           int curr =  q.remove();

           if(!vis[curr])
           {
            // visit current ;
           // step 1 ; print the value;

           System.out.print(curr+" ");

           // step 2;
           vis[curr] = true;
           // step 3 to find all the neighours for any vertexes;
           for (int i = 0; i< graph[curr].size(); i++)
           {
            Edge e = graph[curr].get(i);
            q.add(e.dest);
           }
           }

        }
    }

    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean vis[])
    {
      // visit current 
      System.out.print(curr+" ");

      vis[curr] = true;

      for(int i = 0; i< graph[curr].size(); i++)
      {
         Edge e = graph[curr].get(i);
         if(!vis[e.dest])// here we check can our neighour is visit or not;
         {
            dfs(graph,e.dest,vis);
         }
      }
    }
   public static void main(String args[])
   {
      int v = 7;
      ArrayList<Edge>graph[] = new ArrayList[v];
      createGraph(graph);
      bfs(graph);
      dfs(graph , 0, new boolean[v]);

   }
}
