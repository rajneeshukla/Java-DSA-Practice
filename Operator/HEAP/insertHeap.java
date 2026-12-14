/*package HEAP;
import java.util.*;
public class insertHeap 
{

    public static class Heap
    {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data)
        {
            //add at last position
            arr.add(data);


            int x = arr.size()-1;// x is my child index;
            int par = (x-1)/2;  //par index;
            
            while(arr.get(x) < arr.get(par))//O(logn);
            {
                //swap
                int temp =arr.get(x);
                arr.set(x,arr.get(par));
                arr.set(par,temp);

                // we also update our pointer ;
                x= par;
                par = (x-1)/2; 
            }
        }

        public  int peek()
        {
            return arr.get(0);

        }
        public boolean isEmpty()
        {
            return arr.size()==0;
        }
    }
 public static void main(String args[])
 {
  Heap pq = new Heap();// so basically in the jcf heap and the priority Queue both are implement by the heap data structure;

  pq.add(1);
  pq.add(2);
  pq.add(3);
  pq.add(4);

  while(!pq.isEmpty())// why this give us error
  {
    System.out.print(pq.peek());
    
  }
 }   
}*/
