package DSA;
import java.util.*;
public class stack2 {
    public static boolean isValid(String str){
        Stack<Character> s= new Stack<>();
        for (int i = 0; i<str.length();i++){
            char ch = str.charAt(i);// why we use here ch ;
            //openning case:
            if(i=='('||i=='{'||i=='['){
                s.push(str.charAt(i));
            // closing case:check if stack is empty when we have only closed bracket thent he stack is empty becuase if condition never true and push anything in the stack so stack is epmty
            }else{
                if(s.isEmpty()){
                    return false;
                }
                if( (s.peek()=='('&& ch==')')||(s.peek()=='{'&&ch=='}')||(s.peek()=='['&& ch==']')){// pair the form
                    // if pair is form then pop the element from the peek
                    s.pop();


                }else{
                    return false;
                }

            }

        }
        if(s.isEmpty()){// here we check if after the for loop end we have empty str mean this is valid and return true;
            return true;
        }else{
        return false;// if str is not empty means our string have left some pararnethesis so we return false;
        }
    }
    // duplicate parenthesis :
    public static boolean isDuplicate(String str){
        Stack<Character> s = new Stack<>();
        
        
        for ( int i = 0; i<str.length();i++){
            char ch = str.charAt(i);
            // closing;
            if(ch==')'){
                int count = 0;
                while(s.peek()!='('){
                    s.pop();
                    count++;
                }
                if(count<1){
                    return true;// duplicate exists
                }else{
                    s.pop(); // openning pair
                }
            }else{// opening
                s.push(ch);

            } 

            
        }
        return false;



    }
    // max area in histogram;
    public static void maxArea(int arr[]){// pass array of heights
        int maxArea = 0;
        int nsr[]= new int[arr.length];
        int nsl[]= new int[arr.length];
        // next smaller right ;
        Stack<Integer> s = new Stack<>();
        for (int i = arr.length-1;i>=0;i--){
            while(!s.isEmpty()&&arr[s.peek()] >=arr[i]){// we rem0ve big from the stack for search largest number ;
                s.pop();
            }
            if (s.isEmpty()){
                nsr[i]=arr.length;
            }else{
                nsr[i]=s.peek();
            }
            s.push(i);
        }
        s = new Stack<>();// we just here empty the stack 
        for (int i =0; i<arr.length;i++){
            while(!s.isEmpty()&&arr[s.peek()] >=arr[i]){// we rem0ve big from the stack for search largest number ;
                s.pop();
            }
            if (s.isEmpty()){
                nsl[i]=-1;
            }else{
                nsl[i]=s.peek();
            }
            s.push(i);
        }
    // current area calculate area: width = j-i-1=nsr[i]-nsl[i]-1
    for(int i=0;i<arr.length;i++){
        int height = arr[i];
        int width = nsr[i]-nsl[i]-1;
        int currArea = height*width;
        maxArea = Math.max(currArea,maxArea);

    }
    System.out.println("maxArea in hexogram="+maxArea);

    }
public static void main(String args[]){
     int arr[]={2,4,4};
    maxArea(arr);
    
}
    
}
