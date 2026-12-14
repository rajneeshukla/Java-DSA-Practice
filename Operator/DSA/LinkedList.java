package DSA;

public class LinkedList {
    
    public static class Node{
        int data;
        Node next;
        //null has a only one datatype which is Node;
        // now we make constructor of this where  we pass data as  a parameter  and then we intialize like this.data is data and this.next= null;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }


    public static Node head;
    public static Node tail;
    public static int size;// make a size function who java intiallize 0;
    // we make a method in linked list for add for last everything
    
        
        
        
        public void addFirst(int data){
             // step1 = create  new node like create an object;
            Node newNode = new Node(data); // the yellow think is our object //
            size++;
        if(head== null){// case 2 if our linkedlist is null then our new node becomes head and tail;
            head=tail=newNode;
            return;
        }
        // step2 = newNode next = head
        newNode.next= head;//link the new node with head node;
        // step3  head=newNode
        head = newNode;
    }
    public void addLast(int data){
        Node newNode = new Node(data);// we create an node which is new node 
        size++;
        if(head==null){
            head=tail=newNode;
            // newNode=head; both are the correct but the we write both in a single line instead of write in double line;
            //newNode=tail;
            return;
        }
        tail.next=newNode;
        tail=newNode;

    }
    public void print(){
        if(head==null){
            System.out.println(" empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void add(int idx,int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp=head;
        int i =0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
            newNode.next=temp.next;
            temp.next=newNode;

        

    }
    //here we delete out node first value then we return the value of delted node that why we use int
    public int removeFirst(){
        if(size==0){// case 01 if our ll in epty and one thing when you remove you decrese also the size of ll;
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){//case 02 if our ll is size one;
            int val=head.data;
            head=tail=null;
            size=0;// here we update our size or ll;
            return val;

        }
        int val=head.data;
        head=head.next;
        size--;//here we decrease the size because we remove one so we decresas by 1;
        return val;
    }
    // search by iteration;
    public int itrSearch(int key){
        Node temp=head;
        int idx=0;
        while(temp!=null){
            if(temp.data==key){
                return temp.data;
            }
            temp=temp.next;
            idx++;
        }
        return -1;
    }
    public int helper(Node head,int key){
        if(head==null){
            return -1;

        }
        if(head.data==key){
            return 0;// 0 means index we return 0 index 
        }
        // here we check can our key also exist in next node or not so we call the helper function again;
        int idx=helper(head.next,key);
        if(idx==-1){
            return -1;
        }
        // if found then return index + 1;
        return idx+1;

    }
    public int recSearch(int key){// recursive call time and space complexity becomes liner 
        return helper(head,key);

    }
    //reverse a linked list by iteration;
    public void reverse(){
        Node prev = null;// i write here head so my loop run n times;
        Node curr = tail=head;
        Node next ;// next ko hamesha loop mein initialize karna chahiye curr.next;
        while(curr!=null){
           next=curr.next;
           curr.next=prev;
           prev=curr;
           curr=next;

        }
        head=prev;
    }
    //find and remove the nth node from the end;\
    public void deletenthfromN(int n){
        //calculate size;
        int size=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            size++;
        }
        if(n==size){// if we want to delete the  head;
            head=head.next;// when head assigh as head.next so garbage colloector automatically delete the head;
            return ;

        }
        /// in other case we reach the valuse size n-1;
        int i=1;
        int iToFind=size-n;
        Node prev= head;
        while(i<iToFind){
            prev=prev.next;
            i++;

        }
        prev.next=prev.next.next;// this just not point the next value and print next to next so that the nth node delete;
        return;
    }
    // check if a number is palilndrome or not;
    public Node findMid(Node head){// step 1 where we find mid;
        Node slow=head;
        Node fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;//slow is here middle 
    }
    public boolean checkPalindrome(){// mid is both sides null both means for left and also for right;
        if(head==null||head.next==null){
            return true;
        }
        // step 1 to find the mid ;
        Node midNode=findMid(head);
        // step 2 reverse the second half;
        Node prev=null;
        Node curr=midNode;
        Node next;
        while (curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node right=prev;// right half ka head;
        Node left=head;
        //step 3 check can left half equal to right half;
        while(right!=null){
            if(left.data!=right.data){
                return false;// because if any index we found not equal so means this is not palindrome so simplay we written false;
            }
            left = left.next;// if our if condition true then we update our left and right pointer by next
            right = right.next;
        }
        return true;// if we not find any time mismatch value;


    }
    




    public static void main(String args[]){
        LinkedList ll = new LinkedList();// why here we got an error;
        //ll.head=new Node(1);//here we create an node who store the 1 
        //ll.head.next=new Node(2);// here we create an node who store the 1 node next which is 2
        
        ll.addFirst(2);
        ll.addFirst(2);
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(2);
        //ll.add(2,2);

    
       // ll.deletenthfromN(3);
        ll.print();
        System.out.println(ll.checkPalindrome());

        


    }
}

    



