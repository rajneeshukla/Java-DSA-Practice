/*package bstpart2;
import java.util.*;
public class AVL 
{
    public static class Node
    {
        int data,height;
        Node left,right;

        Node (int data)
        {
            this.data = data;
            height = 1;
        }
    }


    public static Node root;

    public static int height(Node root)// height function for the height where we first check height does not equl to null 
    // if yes then return 0 is this case when we at leaf node another return height of the node means node have some leaf 
    {
        if(root == null)
        {
         return 0;
        }

        return root.height;
    }

    public static int getBalance(Node root)
    {
        if(root == null)
        {
            return 0;
        }

        return height(root.left) - height(root.right);
    }

    public static Node insert(Node root,int key)
    {
        if(root == null)
        {
            return new Node(key);//  if Avl is null so the new key create as a new node then for this new node we check can this is null
            // no this is not null because now in avl the new key is insert;
        }

            if(key<root.data)// the place which is correct for the insert of the key in the bst;
                root.left = insert(root.left,key);
            else if (key > root.data)
                root.right  = insert(root.right,key);
            else 
                return root;// duplicate key are not allowed

            //Update root height 
            root.height = 1+Math.max(height(root.left),height(root.right));

            // Get root's balance factor
            int bf = getBalance(root);

            // left left case
            if(bf>1 && key<root.left.data)
                return rightRotate(root);

            // rigth right case;
        
    }
    public static void main (String args[])
    {
      root = insert(root,10);
      root = insert(root,20);
      root = insert(root,30);
      root = insert(root,40);
      root = insert(root,50);
      root = insert(root,25);

      preorder(root);
      
    }
    
}*/
