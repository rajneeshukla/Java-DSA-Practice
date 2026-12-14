package DSA.BinaryTree2;
import java.util.*;
public class DiameterofaTree 
{
    public static class Node
    {
        int data;
        Node left;
        Node right;

        Node (int data)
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
    public static int Diameter2(Node root)
    {
        if(root==null)
        {
            return 0;
        }

        int ld = Diameter2(root.left);
        
        int lh = height(root.left);

        int rd = Diameter2(root.right);// means all the nodes in left side only not root of first level;
        int rh = height(root.right);

        int selfDiameter = lh+rh+1;// means rh max and lh max +1 means the tree which we include our nodes for max;

        
        return Math.max(selfDiameter,Math.max(ld,rd));// first he find max from rd and ld then he compare with selfDiameter;
    }
    

    // Approach second for linear timr complexity;

    public static class Info
    {
        int diam;
        int ht;

        public Info(int diam, int ht)
        {
            this.diam = diam;
            this.ht = ht;
        }

    }
    public static Info diameter(Node root)
    {
        if(root==null){
            return new Info(0,0);
        }
        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.diam,rightInfo.diam),leftInfo.ht+rightInfo.ht)+1;
        int ht = Math.max(leftInfo.ht, rightInfo.ht)+1;

        return new Info(diam,ht);// return our answer in the form of object;
    }
    public static void main (String args[])
    {
       Node root = new Node(1);// root is object here;
       root.left = new Node(2);
       root.right = new Node(4);
       root.left.right = new Node(5);
       root.right.left = new Node(6);
       root.right.right = new Node(7);
       
    }
}
