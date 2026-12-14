import java.util.*;
public class Practice 
{
    ArrayList<Integer> arr = new ArrayList<>();

    public void Add(int data)
    {
       arr.add(data); 
         
       int child = arr.size()-1;
       int parent = (child-1)/2;

       while(child > 0 && arr.get(child) < arr.get(parent))
       {
        // swap;
        int temp = arr.get(child);
        arr.set(child,arr.get(parent));
        arr.set(parent,temp);

        // for update our temp;
        child = parent;
        parent = (child-1)/2;
       
       }


    }
    public void peek()
    {
        System.out.print(arr.get(0));
    }
    public boolean isEmpty()
    {
     return arr.isEmpty();   
    }
    public static void main(String args[])
    {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(2);
        pq.add(3);
        pq.add(4);
        pq.add(5);
        pq.add(10);

        while(!pq.isEmpty())
        {
            
            System.out.print(pq.remove()+" ");
        }
    }
}
