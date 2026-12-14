package DSA.BinaryTree;
import java.util.*;
public class postorder 
{
    static class Node// we give the same name of class as a node another we find an error node variable not resolve;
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

    public  static class BinaryTree
    {
        static int idx = -1;
        public static Node BuildTree(int nodes[])
        {
            idx++;
            if(idx>=nodes.length)
            {
              return null;
            }
            if(nodes[idx] == -1)
            {
                return null;
            }
            
            Node newNode =  new Node (nodes[idx]);

            newNode.left =(BuildTree(nodes));
            newNode.right=(BuildTree(nodes));

            return newNode;
        }
        
    
    public static class PostOrder
    {
        static int idx = -1;
        public static void PostOrder(Node root)
        {
            idx++;
            if(root==null)
            {
                return;
            }
            PostOrder(root.left);
            PostOrder(root.right);
            System.out.print(root.data+" ");

        }
    }
    

    public static void levelOrder(Node root)
    {
        if(root == null)
        {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        
        while(!q.isEmpty())
        {
           Node currNode = q.remove();
        if(currNode == null)
        {
            System.out.println();
           
           if(q.isEmpty())
           {
            break;
           }else{
            q.add(null);
           }
        }else{
            System.out.print(currNode.data+" ");
            if(currNode.left!=null)
            {
                q.add(currNode.left);
            }
            if(currNode.right!=null)
            {
               q.add(currNode.right);
            }
            
        }
    }
    }
}

    public static void main(String args[])
    {
        int  nodes[] = {1,2,4,-1,-1,5,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.BuildTree(nodes);
        tree.levelOrder(root);
    }
    
}
