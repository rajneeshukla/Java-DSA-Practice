package DSA.BinaryTree2.BinaryTree3;
import java.util.*;
public class mindistance2noode 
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
    public static Node lca2 (Node root,int n1, int n2)
    {
        if(root == null)
        {
            return null;
        }
        if(root.data == n1 || root.data == n2)
        {
            return root;
        }

        Node leftLca=lca2(root.left,n1,n2);
        Node rightLca=lca2(root.right,n1,n2);

        // left lca = val and righlca = null
        if(rightLca == null)
        {
            return leftLca;
        }
        if(leftLca == null)
        {
            return rightLca;
        }

        return root;

    }

    public static int lcaDist(Node root,int n)
    {
        if(root == null)
        {
            return -1;
        }
        if (root.data ==  n)
        {
            return 0;
        }
        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right,n);

        if(leftDist == -1 && rightDist == -1)
        {
            return -1;
        }else if( leftDist == -1)
        {
            return rightDist+1;
        }else
        {
            return leftDist+1;
        }

    }

    public static int minofTwo(Node root, int n1, int n2)
    {
      Node lca = lca2(root,n1,n2);
      int dist1 = lcaDist(lca,n1); //from lca to n1 distance is mine n1 distance 
      int dist2 = lcaDist(lca,n2);// from lce to n2 distance is mine n2 distance

      return dist1+ dist2;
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

    int n1 = 4, n2 = 5;
    System.out.print(minofTwo(root,4,5));
    
    }
    
}
