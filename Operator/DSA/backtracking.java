package DSA;

public class backtracking {
    public static void main(String args[]){
    /*int arr[]= new int[5];//we make it a null array because in the array the value fill by our recursive call
    changeArr(int arr[],0, 1); // here we pass index is 0 and value 2;
    printArr(arr);
    String str ="abc";
    findPermutation(str,"");// in the line 68 we call recursively so we take an recursively call like infinite loop where out loop never small he increase un every call so first correct the code then run the code 
    int n= 4; 
    char board[][]= new char[n][n];// means a n by n grid or chess board where we declare n=4 means 4 by 4
    for(int i = 0; i<n;i++){
        for(int j=0; j<n;j++){
            board[i][j]='x';

        }
    }
    nQueens(board,0);*/
    int n=3,m=3;
    System.out.println(gridWays(0,0,n,m));
    }
    

    public static void changeArr(int arr[], int i, int val){
        //base case;
        if ( i== arr.length){
            
            printArr(arr);
            return;
        }

        //recursion means our kaam 
        arr[i]=val;// asign our arr i value in the val 
        changeArr(arr,i+1,val+1); // after storing the value we update our index and value also by one        
        arr[i]=arr[i]-2;// after thid when our recursive call return we do another work wheere we sub by 2 our every ind value and also backtraking step

    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"");
        }
    }
    // print the subset of set ;
    public static void findSubsets(String str, String ans, int i){
        // base case 
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("null");
            }else{
                System.out.println(ans);
            }
            

            return;
        }



        // recursion 
        //yes choice 
        findSubsets(str,ans+str.charAt(i),i+1);
        //no choice 
        findSubsets(str ,ans,i+1);// if we not add then also we increase i because for ask the next choice ;

        }
        //  find and print all permutation of a string;
        public static void findPermutation(String str, String ans){
            // base case
            if(str.length()==0){
                System.out.println(ans);
                return;
            }

            // recursion 
            for(int i =0; i<str.length();i++){
                char curr=str.charAt(i);
                //"abcde"="Ab""de"="abde"
                str = str.substring(0,1) + str.substring(i+1);
                findPermutation(str,ans+curr);
            }

    }
    // N QUEENS
    public static boolean isSafe(char board[][],int row,int col){
        //vertical up
        for(int i=row-1;i>=0;i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        //diagonal left
        for(int i=row-1,j=col-1; i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        // diagonal right up 
        for(int i=row-1,j=col+1; i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }

    }
    return true;
}
    public static void nQueens(char board[][],int row){
        // base case 
        if(row==board.length){
            printBoard(board);
            return;
        }
        // column loop
        for(int j=0;j<board.length;j++){
            if(isSafe(board,row,j)){
            
            board[row][j]='Q';
            nQueens(board,row+1);//funtion call
            // here we can just sit our queen wothout thinking about this is safe or not 
            board[row][j]='x';
            }
        }
    }
    public static void printBoard(char board[][]){
        System.out.println("------chess board -------");
        for(int i=0;i<board.length;i++){
           for(int j=0;j<board.length;j++){
            System.out.print(board[i][j]+" ");

           }
           System.out.println();
        }
    }
    //total ways for grid 
    public static int gridWays(int i, int j, int n, int m){
        if(i==n-1&&j==m-1){//condition for last cell
            return 1;
        }else if(i==n||j==n){// for boundary cross condition;
            return 0;
        }
        

        
        int w1 = gridWays(i+1,j,n,m);
        int w2 = gridWays(i,j+1,n,m);
        return w1 + w2;
    }
}



