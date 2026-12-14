package DSA.BinaryTree;
import java.util.*;

public class heightofatree
{
    static class Node// we make the same name of the class while create the node;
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
    public static int height(Node root)
    {
        if(root==null)
        {
            return 0;
        }

        int  lr = height(root.left);
        int  rr = height(root.right);

        return Math.max(lr,rr)+1;
    
    }
    public static void main (String args[])
    {
       Node root = new Node(1);// root is object here;
       root.left = new Node(2);
       root.right = new Node(4);
       root.left.right = new Node(5);
       root.right.left = new Node(6);
       root.right.right = new Node(7);
       System.out.println(height(root));
    }
} 
    

