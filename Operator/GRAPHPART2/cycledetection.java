package Operator.GRAPHPART2;
import java.util.*;
public class cycledetection 
{
    static class Edge
    {
        int src ; 
        int dest;

        public Edge(int s , int d)
        {
            this.src = s;
            this.dest = d;
        }
    }
    // O(V+E);n
    static void createGraph(ArrayList<Edge> graph[])
    {
        for(int i = 0; i<graph.length; i++)
        {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));
        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,2));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,1));

        graph[3].add(new Edge(3,0));
        graph[3].add(new Edge(3,4));

        graph[4].add(new Edge(4,3));
        

    }

    public static boolean detectCycle(ArrayList<Edge>[] graph)
    {
        boolean vis[] = new boolean [graph.length];
        for(int i = 0; i<graph.length; i++)
        {
            if(!vis[i])
            {
               if( detectCycleUtil(graph, vis, i , -1)){// because when we call for our parent so he has no parent that,s why here we use -1;
                return true;
                }
            }
        }
        return false;
    }

    public static boolean detectCycleUtil(ArrayList<Edge> [] graph, boolean vis[], int curr, int par)
    {
        vis[curr] = true;

        for(int i = 0; i<graph[curr].size(); i++)
        { 
            Edge e = graph[curr].get(i);
            if(!vis[e.dest])
            {
                if(detectCycleUtil(graph, vis, e.dest, curr))
               return true; // case 3;
            }
            // case 1;
            
            else if(vis[e.dest] && e.dest != par)
            {
                return true;
            }
            //  in esle case constinue and contnue automatically work by loop ;
        }
        return false;
    }

    public static void main (String args[])
    {  
       int v = 5;
       ArrayList<Edge> graph[]= new ArrayList[v];
       createGraph(graph);

       System.out.println(detectCycle(graph));// here the graph ise this main class graph ;
    }
}
