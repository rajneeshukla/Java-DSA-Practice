package Operator.GRAPHPART;
import java.util.*;
public class creategraph 
{
    static class Edge
    {
        int src;
        int dest;
        int wtl;

        public Edge(int s , int d, int w)
        {
            this.src = s; 
            this.dest = d;
            this.wtl = w;
        }
    }
    public static void main(String args[])
    {
        int v = 5;// because when we know the size of vertex then me make the correct size of array ;
        //Arraylist is a type of our graph like int , bool, string;
        ArrayList<Edge>[] graph  = new ArrayList[v];// here we pass the al size which is equal to the vertex so here v means 4 so create 4 size of arraylist;
        
        for(int i = 0; i<v;i++)
        {
            graph[i] = new ArrayList<>();
        }

        // now store 0 vertex;

        graph[0].add(new Edge(0,1,5));

        // now store on 1 vertex;

        graph[1].add(new Edge(1,0,5));
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,3));

        // now on vertex no 2;

        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,1));
        graph[2].add(new Edge(2,4,2));

        // now on vertex no 3;

        graph[3].add(new Edge(3,1,3));
        graph[3].add(new Edge(3,2,1));

        // now lets add another graph means 4 vertex;

        graph[4].add(new Edge(4,2,2));

        // for find  2 neighours  we run a loop
        for(int i = 0; i<graph[2].size();i++)
        {
            Edge e = graph[2].get(i);//src,dest,w; if we get i of 0 t0 1 so the all dest is our answer;
            System.out.println(e.dest);
        }
            
        
    }  
}
