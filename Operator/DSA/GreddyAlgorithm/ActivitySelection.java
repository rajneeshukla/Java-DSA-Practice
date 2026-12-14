package DSA.GreddyAlgorithm;
import java.util.*;
public class ActivitySelection {
    public static void main(String args[]){
        int start[] = {10,12,20};
        int end[] = {20,25,30};


        // sorting process if our end is not sorted 

       /*  int activities[][]= new int[start.length][3];// here we make coloumn 3 where we store in 0 index and in 1 start and in 2 end
        // and in row  we store a1,a2,a3,an:
        for(int i=0; i<start.length; i++){
            activities[i][0] = i;// in the process of sorting if our index are go anywhere thats why we in starting track and store the index;
            // here we store the at 0 index i at col 1 we store start value at 2 we store we store endof i
            activities[i][1] = start[i];
            activities[i][2] = end[i];
            // change the lower code start end and ans something if we use this 2d array;
        }
        // lamda function is a sort form of big function that is know as lamda;
        Arrays.sort(activities,Comparator.comparingDouble(o -> o[2]));// here we say sorting work on the basis of coloumn 2 means end :
        */
        // end time bases sorted;
        int maxAct = 0;// now we have  0 activity;
        ArrayList<Integer> ans = new ArrayList<>();

        maxAct = 1;// what this max store and what another max store : here we just update the previous
        // here we initialize our maxAct by 1;
        // we dont check here one index we just know our  first index is our first maxAct that why we we start loop from 1
        // but then how we know what is my a1 thats why we use the last end value 
        ans.add(0);
        int lastEnd = end[0];//20

        for(int i = 1; i< end.length; i++){
            if(start[i]>=lastEnd){
               //activity select
               maxAct++;
               ans.add(i);// here what add in the ans;
               lastEnd = end[i];
            }
        }
        System.out.println("max activities="+maxAct);
        for(int i = 0; i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");
        }
        System.out.println();
    }
    
}
