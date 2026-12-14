package HASHMAP;
import java.util.*;
public class set 
{
    public static void main(String args[])
    {
        HashMap<String,Integer> hm = new HashMap<>();

        hm.put("India", 100);
        hm.put("china",150);
        hm.put("us",50);
        hm.put("indonessia",6);
        hm.put("nepal",5);

        // iteration on the hashmap;
        // hm.entrySet() so if we call this then our key and value both are come without using this iteration on the hash map ;
        // we use iteration for we perform condition like function or check what is max or min in the Set or more statement ;

        Set<String> key = hm.keySet();
        System.out.print(key);

        //loop run on the keys and get the value for every keep from the hash map

        for(String k : key)// we here run loop on the key obeject which is create in the set  not the hashmap ;
        {
          System.out.println("keys = "+k+",value"+hm.get(k));
          //first print key the we get the value from the hash map and print ;
        }
    }
    
}
