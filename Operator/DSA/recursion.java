package DSA;

public class recursion {
    public static void main(String args[]){
        
        // System.out.println(power(2,10));why this give us some error
           }
    
// print number from n to 1
/*public static void numbers(int n){
    if ( n==0){
        System.out.println(n);
        return;
    }
    System.out.println(n+"");
    numbers(n-2);
}*/
//print number from 1 to n 

/*public static void numbers(int n){
    if (n==1){
        System.out.println(n+"");
        return;
    
    }
    numbers(n-1);// this is the recursion call after recursion call there no call axcecute the next code
    System.out.println(n);
   // numbers(n+1);

}*/

 /*public static int fact(int n){
    if (n==0){
        return 1;

    }
    int fnm1=fact(n-1);
    int fn = n*fact(n-1);
    return fn;


 }    */    
/*public static int calSum(int n){
    if (n==1){
        return 1;
    }
    int Snm1 = calSum( n-1);// this is our recursion call and after base class hit this is just a garbage statenebt then down statenebt woek mean the nexr line
    int Sn= n+Snm1;
    return Sn;
}*/
/*public static int fibonacci(int n){
    if(n==0||n==1){
        return n;// here i write just 1 so my compoler give me an error ;
    }
    int fib=fibonacci(n-1);
    int fib2= fibonacci(n-2);
    int  fibonacci=fib+fib2;
    return fibonacci;
}*/
/*public static boolean isSorted(int arr[],int i){
    if (i==arr.length-1){
        return true;
    }
    if (arr[i]>arr[i+1]){
        return false;
    }
    return isSorted(arr,i+1);
}*/
/*public static int occurencess(int arr[],int key,int i /*for index){
    if(i==arr.length){
        return -1;
    }  
    if (arr[i]==key){
        return i;
    }
    return occurencess(arr,key,i+1);

}*/
/*public static int power(int x,int n){
    if ( x==1){
        return 1;
    }//return x*power(x,n-1); we also run in a single statement 
    int xnm1= power(x,n-1);
    int xn = x*xnm1; 
    return xn;
}*/// also write optimized way o(log n)
/*public static int optimizedPower(int a, int n){
    if(n==0){
        return 1;
    }
    int halfPowerSq = optimizedPower(a,n/2)*optimizedPower(a,n/2);
    // n is odd
    if(n%2==0){
        halfPowerSq=a*halfPowerSq;
    }
    return halfPowerSq;
}*/
}

