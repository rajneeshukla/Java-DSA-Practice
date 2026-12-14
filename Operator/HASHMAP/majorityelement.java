package HASHMAP;
import java.util.*;
public class majorityelement 
{
    public static void main(String args[])
    {
        int arr [] = {1,3,2,5,1,3,1,5,1};
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i<arr.length;i++)
        {
            if(map.containsKey(arr[i]))
            {
                map.put(arr[i],map.get(arr[i])+1);
            }
        }
    }
}
