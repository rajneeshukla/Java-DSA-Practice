
package dsa_part1;
import java.util.*;

public class leetcode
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
  
  
  public static boolean lca(Node root,int n1,int n2)
  {
    if(root == null)
    {
        
        return false;
    }
    return true;
  }

  public static void main(String args[])
  {
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.right = new Node(6);
  }

    
}

