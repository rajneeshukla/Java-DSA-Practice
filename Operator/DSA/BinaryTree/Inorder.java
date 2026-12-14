package DSA.BinaryTree;
import java.util.*;
public class Inorder {
    static class Node{// we create the name of class is node otherwise we get an erroe;
        int data;
        Node left;
        Node right;

        Node (int data){
            this.data = data;
            this.left = null; 
            this.right = null;

        }
    }
     static class BinaryTree{
        static int idx = -1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(idx>=nodes.length){// this is important this set a boundart another our code give an error out of boundary;
                return null;
            }
            if(nodes[idx] == -1){
               return null;
            }
            Node newNode = new Node(nodes[idx]);// create new node here 

            newNode.left = buildTree(nodes);// we call here build tree for recursion;
            newNode.right = buildTree(nodes);// here recursive call first assign the left node then right node and stop the 
            // or wait until we not reach the base case;
            

            return newNode;
        }  
    
    public static void Inorder(Node root){
        if(root== null){
           return ;
        }
        Inorder(root.left);
        System.out.print(root.data+" ");
        Inorder(root.right);

        

    }
}
    public static void main(String args[]){
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();// for access  the binary tree class;
        Node root = tree.buildTree(nodes);// here root store the value of the buildTree

        tree.Inorder(root);// here we print the value which is store in the root
        

    }
    
}
