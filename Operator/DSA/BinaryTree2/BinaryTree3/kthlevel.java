package DSA.BinaryTree2.BinaryTree3;

public class kthlevel {
    public static class Node
    {
        int data; 
        Node left; 
        Node right;


        Node ( int data)
        {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static void kLevel(Node root,int level,int k)
    {
        if(root == null)
        {
            return;
        }

        if(level == k){
            System.out.print(root.data+" ");
            return;// if level is not equal to k means we go for call our subtree;
        }
        kLevel(root.left,level+1,k);
        kLevel(root.right,level+1,k);
    }
    
    public static void main(String args[])
    {
       Node root = new Node(1);// root is object here;
       root.left = new Node(2);
       root.left.left = new Node(3);
       root.right = new Node(4);
       root.left.right = new Node(5);
       root.right.left = new Node(6);
       root.right.right = new Node(7);

       int k = 3;
       kLevel(root,1,k);
       
    }
    
}
