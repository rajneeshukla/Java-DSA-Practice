package HASHMAP;
import java.util.*;
public class treemap 
{
 public static void main(String args[])
 {
    TreeMap<String ,Integer> hm = new TreeMap<>();

    hm.put("india",100);
    hm.put("china",150);
    hm.put("us",50);
    hm.put("indonessia",40);// here india print first then pritn indonessia why because ind both have but after that india hava i which 
    // is smaller than indonessia o so that,s why india print first then print indonessia;

    System.out.print(hm);
 }   
}
