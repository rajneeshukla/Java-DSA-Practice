package DSA.BinaryTree;
import java.util.*;
public class countoftree 
{
    public static class Node
    {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data =  data;
            this.left = null;
            this.right = null;

        }
    }
    public static int count(Node root)
    {
        if(root == null){
            return 0;
        }
        int leftcount = count(root.left);
        int rightcount = count(root.right);

        int totalcount = (leftcount+rightcount+1);

        return totalcount;
    }
    public static void main (String args[])
    {
       Node root = new Node(1);// root is object here;
       root.left = new Node(2);
       root.right = new Node(4);
       root.left.right = new Node(5);
       root.right.left = new Node(6);
       root.right.right = new Node(7);
       System.out.println(count(root));
    }
} 
    

