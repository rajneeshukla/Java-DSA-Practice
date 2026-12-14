package HEAP;
import java.util.*;
public class RemovInHeap 
{
    ArrayList<Integer> arr = new ArrayList<>();
    // O(logn)
    public void heapify(int i)// heapefy get the ind which he was call for the checking;
    {// i means our root;
       int left = 2*i+1;// i means our root;
       int right = 2*i+2;
       int minIdx = i;// assign min in i which is always our root before the changes also i change when we go on different root ;


       if(left< arr.size() && arr.get(minIdx) >arr.get(left))
       {
        minIdx = left;
       }
       if(right < arr.size() && arr.get(minIdx)>arr.get(right))
       {
        minIdx =right;
       }

       if(minIdx != i)// i means our root;
       {// swap if our root is not correct becuase the upper if is check for the correct heap means the condition if we delete the node but our root is fixed now ;
    
        // swap 
        int temp = arr.get(i);// i means our root;
        arr.set(i,arr.get(minIdx));
        arr.set(minIdx,temp);
        // if i can fix the not tree
        // but if not fix for other root so be again call our heapify for other root;

        heapify(minIdx);
       }
    }
    public int remove()
    {
        
        int data = arr.get(0);
        // step 1 : swap first and last;

        int temp = arr.get(0);
        arr.set(0,arr.get(arr.size()-1));
        arr.set(arr.size()-1,temp);

        // step2: delete last;
        arr.remove(arr.size()-1);

        // step3 : 
        heapify(0);
        return data;
    }
    

    // check my heap empty or not 
    public  boolean isEmpty()// if you write here static the booleans gives you error just ask why give this an eror;
    {
        return arr.size() == 0;
    }


    public static void main(String args[])
    {
        
    }
    
}
