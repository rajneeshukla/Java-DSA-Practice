package HEAP;
import java.util.*;
public class JCF {
    public static void main(String args[])
    {

        // create an priorityQueue;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        // if we want the reverse order peek so we simply pass the comparator.reverseOrder() in our priority queue;
        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Comparator.reverseOrder());
        // comparator is an interfaces in the java for the comparison ;

        pq.add(3);// O(logn)
        pq.add(4);
        pq.add(1);
        pq.add(7);

        while(!pq.isEmpty())
        {
            System.out.println(pq.peek());//O(1)
            pq.remove();//O(logn)
        }
    }
    
}
