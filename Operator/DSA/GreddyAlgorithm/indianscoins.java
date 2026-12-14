package DSA.GreddyAlgorithm;
import java.util.*;
public class indianscoins {
    public static void main(String args[]){
        Integer coins [] = {1,2,5,10,20,50,100,500,2000};// we use here integer class because this is necessary for the sort in descending order;

        Arrays.sort(coins, Comparator.reverseOrder());

        int count = 0;
        int amount = 590;
        ArrayList<Integer> ans  = new ArrayList<>();

        for(int i=0; i<coins.length; i++){
            if(coins[i]<=amount){
               while(coins[i]<=amount){
                count++;
                ans.add(coins[i]);
                amount -=coins[i];
               }            }
        }
        System.out.println(count);

        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+"notes:");
        }
        System.out.println();
    
    
    }
}
