package GRAPHPART5;
import java.util.*;
public class citiesmincost  
{
    // we solve on the base of object ;
    static class Edge implements Comparable<Edge>
    {
        // we know that the src if we at 1 index so out edge is 1 same as for 2 so here we store edge properties like dest and weight;
        int dest; 
        int cost;

        public Edge(int d, int c)
        {
            this.dest= d; 
            this.cost = c; 
        }
        @Override
        public int compareTo(Edge e2)//here we solve on the basis of object; i think ask from the buddy;
        {
            return this.cost- e2.cost;

        }

    }

    public static int connectCitiese(int cities[][])
    {
      PriorityQueue<Edge> pq = new PriorityQueue<>();
      boolean vis[] = new boolean[cities.length];

      pq.add(new Edge(0, 0)); // here we add dest and const but why not src because we know that in which idx we have the idx itself is src;
      int finalCost = 0; 

      while(!pq.isEmpty())
      {
        Edge curr= pq.remove();
        if(!vis[curr.dest])
        {
           vis[curr.dest] = true;
           finalCost+= curr.cost; // the q am i currently added we also add the cost ot that q;
           for(int i= 0; i<cities[curr.dest].length; i++)
           {
            if(cities[curr.dest][i]!= 0)
            {
                pq.add(new Edge(i,cities[curr.dest][i])); // one is dest and other is const i think ;
            }
           }
        }
      }
      return finalCost;
    }
   public static void main(String args[])
   {
      int cities[][] = {{0,1,2,3,4},{1,0,5,0,7},{2,5,0,6,0},{3,0,6,0,0},{4,7,0,0,0}};
      System.out.println(connectCitiese(cities));

   }    
}
