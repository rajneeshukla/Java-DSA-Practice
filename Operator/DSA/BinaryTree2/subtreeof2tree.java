package DSA.BinaryTree2;
import java.util.*;
public class subtreeof2tree 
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
  public static boolean isIdentical(Node node,Node subRoot)
  {
    if(node == null ||subRoot == null)
    {
    return true;
    }else if(node == null || subRoot == null || node.data!=subRoot.data){
        return false;
    }
    
    if(!isIdentical(node.left,subRoot.left))
    {
        return false;
    }

    if(!isIdentical(node.right,subRoot.right))
    {
        return false;
    }
    return true;
    // return true means all the not identical condition are become false so we return true
  }
  public static boolean issubTree(Node root, Node subRoot)
  {
  if (root == null)
  {
    return false;
  }
  
    if (root.data== subRoot.data)
    {
       if(isIdentical(root,subRoot))
       {
        return true;
       }
    }
       boolean leftans = issubTree(root.left,subRoot);// if exits then return true another return false;
       boolean rightans = issubTree(root.right,subRoot);// check here our 2 step which say check if our root == subtree root
       // then we simply check step 2 means chechk identical of left subtree or right subtree with tree;
       
       return leftans || rightans;
       // return isSubtree(root.left,subroot)|| isSubtree(root.right,subtree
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
       

       Node subRoot = new Node(2);
       subRoot.left = new Node(4);
       subRoot.right = new Node(5);
       System.out.println(issubTree(root,subRoot));
 }
    
}
