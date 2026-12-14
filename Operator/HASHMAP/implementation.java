package HASHMAP;
import java.util.*;
public class implementation 
{                      // k=key,v =value
   static class HashMap<K,V> {// generic parameter  means which run for every datatype because in startin we dont know what is our key datatype;
    private class Node{// in node we have two value one is key and second is value;
        K key;
        V value;

        public Node(K key,V value)
        {
            this.key = key ;
            this.value = value;
        }
    }
        private int n;//n total number of nodes that is currently exits in my array ;
        private int N;
        private LinkedList<Node> buckets[];//N buckets is our array and store linkedlist so we use linked list array
       
        @SuppressWarnings("unchecked")//because when you make a arrayll without give her datatype so he give an warning and not run 
        // your code thats whay we use this for comprees the warning;
        public HashMap()
        {
            
            this.N = 4;
            this.buckets = new LinkedList[4];// linked list type buckets and size is 4 / for this line we use @compressWarnings;
            for(int i =0; i<4; i++)
            {
                this.buckets[i] = new LinkedList<>();// then we go on one by one on buckets and create an empty linked list why we create a
                // empty linked list anotther we go on every buckets and checks can here ll is exits or not but after this in every buckets
                // atleast ont ll is create or exits;
            }
        }
        private int hashFucntion(K key)
        {
           int hc = key.hashCode();
           return Math.abs(hc)%N; // absolute value means if negative then convert into positive and if positive then return a positive; 
           // and we dont know what he return the value hashcode so we use module of the hc for the return ans in our index size range;  
        }
        public int SearchInLL(K key,int bi)
        {
            LinkedList<Node> ll = buckets[bi]; // we store our buckets in ll and now we start a loop on the ll ;
            int di = 0;
            for(int i = 0; i<ll.size(); i++)
            {
                Node node = ll.get(i);
                if(node.key == key ){// check can my node key equal to the key 
                return di;
            
                }
                di++;

            }
            return -1;
    }
        @SuppressWarnings("unchecked")
        public void rehash()
            {
               LinkedList<Node> oldBuck[]  = buckets;
               buckets = new LinkedList[N*2];
               N = 2*N;

               for(int i = 0;i<buckets.length;i++)
               {
                buckets[i] = new LinkedList<>();
               }


               // node  -> add in buckets one by one get then put on the buckets;
               for(int i = 0; i<oldBuck.length;i++)
               {
                   LinkedList <Node> ll = oldBuck[i];
                   for(int j =0; j<ll.size(); j++)
                   {
                    Node node = ll.remove();
                    put(node.key, node.value);
                   }
               }
            }
        
        public void put(K key, V value)
        {
            //step 1 give the buckets from hash fuction;
           int bi =  hashFucntion(key);
           // step 2 search on the linked list and return the index which is equal to our key ;
           int di = SearchInLL( key,bi);// case 1:exit our key so we got a valid index & case 2: our key not exist so we return -1 ;


           if(di != -1)// when key is exist so just update the key 
           {
            Node node = buckets[bi].get(di);
            node.value = value;//old value in now equal to the new value;
           }else{
             buckets[bi].add(new Node(key,value));
                 n++;
           }
           
           double lambda = (double)n/N;
           if(lambda > 2.0)
           {
            rehash();
           }
        }   

        public boolean containsKey(K key)
        {
           //step 1 give the buckets from hash fuction;
           int bi =  hashFucntion(key);
           // step 2 search on the linked list and return the index which is equal to our key ;
           int di = SearchInLL( key,bi);// case 1:exit our key so we got a valid index & case 2: our key not exist so we return -1 ;


           if(di != -1)// when key is exist so just update the key 
           {
            return true;
           }else{
             return false;
           }
           
          
        }


        public V get(K key)
        {
            
            //step 1 give the buckets from hash fuction;
           int bi =  hashFucntion(key);
           // step 2 search on the linked list and return the index which is equal to our key ;
           int di = SearchInLL( key,bi);// case 1:exit our key so we got a valid index & case 2: our key not exist so we return -1 ;


           if(di != -1)// when key is exist so just update the key 
           {
            Node node = buckets[bi].get(di);
           return node.value;
           }else{
             return null;
           }
        }


        
        public V remove(K key)
        {
            int bi =  hashFucntion(key);
           // step 2 search on the linked list and return the index which is equal to our key ;
           int di = SearchInLL( key,bi);// case 1:exit our key so we got a valid index & case 2: our key not exist so we return -1 ;


           if(di != -1)// when key is exist so just update the key 
           {
            Node node = buckets[bi].remove(di);
            n--;
            return node.value;
           }else{
            return null;
           }
              
        }

        public ArrayList<K> KeySet()
        {
            ArrayList<K> keys = new ArrayList<>();

            for(int i = 0; i<buckets.length;i++)
            {
                LinkedList<Node> ll = buckets[i];
                
                for(Node node : ll)
                {
                   keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty()
        {
            return n == 0;// means n == 0 root means the node is emppty;
        }
    }
    public static void main(String args[])
    {
        HashMap<String, Integer> hm = new HashMap<>();// we use here hashmapw which is we built in our class not we use the inbuilt function ;
        hm.put("india",100);
        hm.put("china",150);
        hm.put("us",50);
        hm.put("nepal",15);
        
        ArrayList<String> keys = hm.KeySet();
        for(String key : keys)
        {
            System.out.println(keys);
        }

    }
}   

