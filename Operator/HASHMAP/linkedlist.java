package HASHMAP;

import java.util.LinkedHashMap;

public class linkedlist 
{
 public static void main(String args[])
    {
        LinkedHashMap<String , Integer> lhm = new LinkedHashMap<>();
        
        lhm.put("india",100);
        lhm.put("china",150);
        lhm.put("usa",50);
        

        System.out.print(lhm);
    }

    
    
}
