package DSA.BinarySearchTree;
import java.util.*;
public class searchinBST 
{
    public static class Node
    {
        int data ;
        Node left;
        Node right;

        Node(int data)
        {   
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    public static Node insert(Node root,int val)
    {
        if(root == null)// if our node is null;
        {
           root = new Node(val);// create a new node and make him new root;
           return root;
        }

        if(root.data > val)
        {
            root.left = insert(root.left,val);//left subtree;
        }else{
            root.right = insert(root.right,val);
        }
        return root;
    }
    public static void inorder(Node root)
    {
        if(root == null)
        {
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    // search  a key in the binary tree;

public static boolean search(Node root, int key)
{
    if(root == null)
    {
        return false;
    }
    if(root.data == key)
    {
        return true;
    }
    if(root.data>key){
         return search (root.left,key);
    }
    else{
        return search(root.right,key);
    }
}
    
    public static void main(String args[])
    {
        int values[] = {5,1,3,4,2,7};
        Node root = null;

        for (int i = 0; i< values.length; i++)
        {
         root = insert(root,values[i]);
        }

        inorder(root);
        System.out.println();

        if(search(root,20))
        {
            System.out.println("found");

        }else {
            System.out.println("no found");
        }
    }
}
