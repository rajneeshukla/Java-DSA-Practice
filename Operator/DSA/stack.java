
package DSA;
import java.util.*;

public class stack{
    static class Node{
    
        /*static ArrayList<Integer> list=new ArrayList<>();
        public static boolean isEmpty(){
            return list.size()==0;// implement for if size is empty so return the size of stack;
        }
        //push function;
        public static void push(int data){
            list.add(data);
        }
        //pop functionl;
        public static int pop(){
            if(isEmpty()){
            return -1;// if we have a null stack
            }
            int top = list.get(list.size()-1);// first we bring our top then we remove from top of n;
            list.remove(list.size()-1);
            return top;
        }
        //peek
        public static int peek(){
             if(isEmpty()){
            return -1;// if we have a null stack
            }
            return list.get(list.size()-1);
        }*/
       int data;
       Node next;
       Node(int data){
        this.data=data;
        this.next=null;
       }


    }
    static class StackB{
        static Node head = null;
        // make all same function;
        public static boolean isEmpty(){
            return head == null;
        }
        public static void push(int data){
            //when we push anythig in ll that means we declare his as a new node becase in stack it store at top so we update out head after evert addition 
            // check can our stack is empty or not ;
            Node newNode= new Node(data);
            if(isEmpty()){
                head=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
        }
        //pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = head.data;
            head = head.next;  
            return top;
        }
        //peek
        public static int peek(){
            if(isEmpty()){
                return-1;
            }
            return head.data;
        }
        public static void pushAtBottom(Stack<Integer> s, int data){
            if(s.isEmpty()){
                s.push(data);
                return;
            }
            int top = s.pop();
            pushAtBottom(s,data);
            s.push(top);
        }
        public static String reverseString(String str){
            Stack<Character> s = new Stack<>();
            int idx=0;
            while (idx<str.length()){// here we create an idx and we push until the idx smaller than length of string
                s.push(str.charAt(idx));//here we puss in out stack string value22
                idx++;
            }
            StringBuilder result = new StringBuilder("");
            while(!s.isEmpty()){
                char curr = s.pop();// here we pop and store in curr ;
                result.append(curr);

            }
            return result.toString(); // here we return our string;
        }
        public static void reverseStack(Stack<Integer> s){
            if(s.isEmpty()){
                return;
            }
            int top = s.pop();// go upp we pop our memory then go down we push our memory by bottom;
            reverseStack(s);
            pushAtBottom(s,top);

        }
        public static void printStack(Stack<Integer> s){
            while(!s.isEmpty()){
                System.out.println(s.pop());
            }
        }
    }
    // stack span problem;
    public static void stockSpan(int stocks[],int span[]){
        Stack<Integer> s = new Stack<>();
        span[0]=1;
        for(int i= 1;i<stocks.length;i++){
            int currPrice = stocks[i];
            while(!s.isEmpty()&& currPrice>stocks[s.peek()]){
                s.pop();// small element pop then out peek element id highest;

            }
            if(s.isEmpty()){
                span[i]=i+1;

            }else{
                int prevHigh = s.peek();
                span[i]=i-prevHigh;
            }  
            s.push(i);      
        }

    }
    // next greater element for  arr of i ;


    public static void manin(String args[]){
        //StackB s = new StackB();
        //Stack s = new Stack<>(); only write this line and you crreate a stack that is called java package you renove all the upper code just write this and it make your entire stack 
        // we use this implementation in question and in interviews also until interviwers ask a deep implementation of stack so we use the impleamentaiton from the making stack and also the implementaion type like array arraylist or linkedlist;
       /* s.push(1);
        s.push(2);
        s.push(3);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
       Stack<Integer> s= new Stack<>();
       s.push(1);
       s.push(2);
       s.push(3);

       pushAtBottom(s,4);// why this gives us an error and if you learn about error so you become a good coder in fast;
       while(!s.isEmpty()){
        System.out.println(s.pop());

       }
       String str = "abc";
       String result = reverseString(str);
       System.out.println(result);
       Stack<Integer> s= new Stack<>();
       s.push(1);
       s.push(2);
       s.push(3);
       printStack(s);
       reverseStack(s);
       printStack(s);
       int stocks[]={100,80,60,70,60,85,100};
       int span[]=new int[stocks.length];
       stockSpan(stocks,span);// why here give me an error ;
       for(int i=0;i<span.length;i++){
        System.out.println(span[i]+"");
       }*/
       int arr[]={6,8,0,1,3};
       Stack<Integer> s = new Stack<>();
       int nextGreater[] = new int[arr.length];
       for(int i = arr.length-1;i>=0;i++){
        // 1 while
         while(!s.isEmpty()&&arr[s.peek()]<=arr[i]){// arr[s.peek()] arr gives the value of index and s.peek gives the index;
            s.pop();// until the number is smaller comes from the right side;

         }
         if(s.isEmpty()){
            nextGreater[i]=-1;
         }else{
            nextGreater[i]=arr[s.peek()];
         }
         //push the element index'
         s.push(i);
       }
       // for printing the value of nextGreater;
       for(int i=0; i<nextGreater.length;i++){
        System.out.print(nextGreater[i]+"");
       }
       System.out.println();



        
    }
    
}
