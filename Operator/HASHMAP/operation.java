package HASHMAP;
import java.util.*;
public class operation 
{
    public static void main(String args[])
    {
        HashMap <String , Integer> hm = new HashMap<>();

        // Insert 
        hm.put("India",100);
        hm.put("china",180);
        hm.put("us",400);


        System.out.println(hm);

        //Get 
        int population = hm.get("India");
        System.out.println(population);

        System.out.println(hm.get("Indonessia"));

        // conatainsKey;

        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("Indonessia"));

        //remove;

        System.out.println(hm.remove("us"));
        System.out.println(hm);

        // size
        System.out.println(hm.size());

        // isEmpty() || clear
        hm.clear();

        System.out.print(hm.isEmpty());
    }
    
}
