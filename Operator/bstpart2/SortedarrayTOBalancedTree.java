package bstpart2;
public class SortedarrayTOBalancedTree 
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

    public static void preorder(Node root)// for print in the preorder that why we use this ;
    {
        if(root == null)
        {
            return ;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
        
    }

    public static Node createBST(int arr[],int st, int end)
    {
        if(st>end)
        {
            return null;
        }
        int mid = (st+end)/2;
        Node root = new Node(arr[mid]);//here we create a our root which is our mid ;
        root.left = createBST(arr,st,mid-1);
        root.right = createBST(arr,mid+1,end);
        return root;

    }

    public static void main(String args[])
    {
        int arr[]= { 3,5,6,8,10,11,12};

        Node root = createBST(arr,0,arr.length-1);
        preorder(root);
    }
}
