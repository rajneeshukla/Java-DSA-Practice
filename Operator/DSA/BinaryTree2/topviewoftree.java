package DSA.BinaryTree2;
import java.util.*;
public class topviewoftree 
{
 public static class Node
 {
    int data;
    Node left;
    Node right;

    Node(int data)
    {
     this.data = data;
     this.left = null;
     this.right = null;
    }
 }
 
 static class Info{
   Node node;
   int hd ;// horizonatal distance is our basically the key of hashmaps;

   public Info(Node node,int hd)
   {
      this.node = node;
      this.hd = hd;
   }
 }
 

 public static void TopView(Node root)
 {
   Queue<Info> q  = new LinkedList<>();// here we store the object of info not any datatype ;
   HashMap<Integer,Node> map = new HashMap<>();

   int min = 0 ;// for track what is min or max horizontal distandce for out root whose hd is 0;
   int max = 0;

   q.add(new Info(root,0));
   q.add(null);// here we add our null value means our last value which is null ok not q is null;

   while(!q.isEmpty())
   {
      Info curr = q.remove();
      if(curr == null)
      {
         if(q.isEmpty())
         {
         break;
         
      }else{
         q.add(null);
      }
   }else
   {
     
   if(!map.containsKey(curr.hd))// first time my hd is occuring;
   {
     map.put(curr.hd,curr.node);  
   }
   
   if(curr.node.left!=null)
   {
      q.add(new Info(curr.node.left, curr.hd-1));
      min = Math.min(min,curr.hd-1);//because we go on the left side so the hd is subtract by -1 
   }

   if(curr.node.right!= null)
   {
      q.add(new Info(curr.node.right,curr.hd+1));
      max = Math.max(max,curr.hd+1);
   }
   }

 }

 for(int i = min; i<=max; i++)
 {
   System.out.print(map.get(i).data+" ");
 }
 System.out.println();
}

 
 public static void main(String args[])
 {
   Node root = new Node(1);// root is object here;
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.left = new Node(6);
    root.right.right = new Node(7);  

    TopView(root);
 }
}
