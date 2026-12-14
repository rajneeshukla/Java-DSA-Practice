package DSA;
import java.util.ArrayList;
import java.util.Collections;
// we also here use import java.util.*; * means we import java all packages include collection and everything;
public class arraylist {
    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        //1, 8, 6, 2, 5, 4, 8, 3, 7
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3); 
        list.add(7);
        int target=5;
        System.out.println(pairSum(list,target));
    }// here where our main function ends;
        
        // java collection framework;
        //ArrayList<Integer>list=new ArrayList<>();// here list is object and we call object;
        //ArrayList<Float>list1=new ArrayList<>();
        /*ArrayList<String>list2=new ArrayList<>();// same as for Boolean 
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(5);
        list.add(6);
        System.out.println(list.size());*/
        //reverse an array 
        //for(int i=list.size()-1;i>=0;i--){
            //System.out.print(list.get(i));
        //}
        /*
        System.out.println(list);
        // same as we use get operator
    
        int element=list.get(1);
        System.out.println(element);
        list.remove(2);
        System.out.println(list);
        /*  this line gives an error check why this line gives an error *///list.set(2,10);
        //System.out.println(list);
        //System.out.println(list.contains(2));
        //System.out.print(list.contains(6));
        /*int max=Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++){
            if(max<=list.get(i)){
                max=list.get(i);
            }
            
        }
        System.out.println("max value:"+max);*/

        // swap the two numbers:
        // for sort in descending order we Collections sort(list,list.Collections.reverseOrder());
        //Collections.sort(list);// for sort in the ascending ordre ; we import collection for the use of collection class or mothod;
        // comparator ; is a function who define the logic of sorting so if we want change something in sort fnx so we use coprator;
        /*int idx1=1;
        int idx2=3;
        System.out.println(list);
        swap(list,idx1,idx2);
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);*/
        /*ArrayList<ArrayList<Integer>>mainList=new ArrayList<>();
        ArrayList<Integer> list= new ArrayList<>();
        list.add(1);
        list.add(4);
        mainList.add(list);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(3); 
        list2.add(5);
        mainList.add(list2);
        for(int i=0;i<mainList.size();i++){
            ArrayList<Integer> currList=mainList.get(i);//mainlist.get(i) i means all valuse of list because we here want to mainlist and mainlist have only one index because he could bever store anything at him 
            for(int j= 0;i<currList.size();j++){
                System.out.print(currList.get(j)+"");
            }
            System.out.println();

        }
        System.out.println(mainList);*/

    //}
    /*public static void swap(ArrayList<Integer> list, int idx1, int idx2){
        int temp = list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,temp);

    }*/
    // container with  most water 
    /*public static int storeWater(ArrayList<Integer>height){
        int maxWater=0;// this is a global variable 
        // brute force 
        for (int i= 0; i<height.size(); i++){// run from o to n so tc is n
            for(int j=i+1; j<height.size();j++){// he subtract by -1 because after every iteration it have next choice n-1;
                int ht= Math.min(height.get(i),height.get(j));
                int width= j-i; // here if you use i-j then if j is greater he gives you a negative values;
                int currWater=ht*width;
                maxWater = Math.max(maxWater,currWater);
            }
            
        }
        return maxWater;*/
        //optimal approach of maxwater by two pointer;
        public static int optmisedApproach(ArrayList<Integer>height){
            int maxWater=0;
            int lp=0; 
            int rp =height.size()-1;
            while(lp<rp){
                int width=rp-lp;
                int ht=Math.min(height.get(lp),height.get(rp));
                int currWater=width*ht;
                maxWater=Math.max(maxWater,currWater);
                if(height.get(lp)<height.get(rp)){
                    lp++;
                }else{
                    rp--;
                
                }
            }
            return maxWater;
        }
            
        // find if any pair is equal to target; this is a brute force approach ; n*n time complexity 
        // use two pointer approach ; this is a optimal approach ; linear time compleaxity;
        public static boolean pairSum(ArrayList<Integer>List,int target){
            for(int i=0;i<list.size();i++){
                for(int j=i+1;j<list.size();j++){
                    if(list.get(i)+list.get(j)==target){
                        return true;

                    }

                }
                return false;
            }
        }
        // fint the pairsum which is equlal to the target use two pointer approach ;
        //listl=[11,15,6,8,9,10];
        /*
        public static boolean pairSum2(ArrayList<Integer>list, int target){
        int n=list.size();
        int breakingpoint =-1;
        for(int i=0;i<list.get();i++){
        if(list.get(i)>list.get(i+1)){//breaking point
        breakingpoint=i;
        break; after getting the breaking point;
        }
        }
        int lp = bp+1;
        int rp = bp;
        while (lp!=rp){
        here write your 3 case 1. when we met target at ist iteration i+j == target then return true 
        2. when lp + rp < target 
          lp=(lp+1)%n;
          else 
            3. rp=(n+r-1)%n
        }
        }
        rerturn false; if the pair does not exist then we return also false;
        
        */

    }

           

    
    

    



    

