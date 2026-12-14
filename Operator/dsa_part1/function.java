package dsa_part1;
import java.util.*;

public class function {
    public static void printHelloWorld() {
        // block of code wherre function perform
        // wo function jo class ke andhar likhe jate hai hum use method kahte hai;

        
        System.out.println("helloworld");
        System.out.println("helloworld");
        System.out.println("helloworld");
        return;//this is not compulsary when we use void 
        //return;  we write everytime when our function is int but when we use int this return false becuase function 
        // want retrun the count how much time functn run or print;
        
    }
    public static int calculateSum(int nums1 , int nums2/*parameter or formal paramter*/){
       //this int and the other int sum is not same becuase when both are  in the different function they worl as a different 
       //so both variable is different 
        int sum = nums1 + nums2;
       return sum;// we use because the funtion type is int means some return type
    }
    
        //we create a new function by itself and we put in public and outer the main function
       /* Scanner sc = new Scanner(System.in);
        System.out.print("Enter the a:");
        int a = sc.nextInt();
        
        System.out.print("enter the b:");
        int b = sc.nextInt();
        // here we store function with the help oF ASSIgnment operator
        int sum=  calculateSum(a, b/*arguments or our actual paramter */;
       //System.out.println(sum);


       // CALL BY VALUE  2 SIDE OF COIN HWERE 2 SIDE IS PAASS BY REFERENCE 
       // Call by value means create a copy of original value where we store our copy in tem variable
       public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        // if a and b value swap here then our a and b change in everywhere but if we swap/ change in main function he only cahnge in main function
        
       }
       

     ////////????? we make copy in main function or in function an dwhich value is copy of other function mean our function creates copy of original funtion or original function create a copy of our function 
     

    /*public static void main(String args[]){
        
       
        int  a = 5;
        int b = 10;
        //heree we call swap not swap is inbuilt methid
        swap(a,b);
        System.out.println("a="+a);
        System.out.println("b="+b);*/



/// find  the product of two numbers a and b;
    /*public static int product( int a, int b ){
        
        int sum = a*b;
        return sum;

    }
     public static void main(String args[]){
        int a = 3;
        int b = 4;
     // we pass our argument like this also int sum = product(2,5);
     int product = product(a,b);
     System.out.println(product);
     product = product(4,6);
     System.out.println(product);*/

// Factorial of a number, n =4
//factorial 4! = 4*3*2*1;
//
//n!= n*(n-1)*(n-2)......*1;
 //factorial only exits for positive value 
 /*public static int factorial(int n){
    int fact = 1;
    for ( int i = 1; i <= n; i++){
        fact = fact*i;
        /*  1 = 1*1
        fact = 1
       int factorial = factorial(n);
    System.out.println(factorial);
      i updaet 2 to 2
        1 = 1*2
        fact store 2
        i update 3 and fact also update by 2
        2 = 2*3;
        fact store 6 so how the fact code/ logic work*/
    /* }
    return fact;
 }    
 public static void main(String args[]){
    int n = 3;
   factorial = factorial(4);
    System.out.println(factorial);
    System.out.println(factorial(5));*/
 // this is my logic that is also correct after some implementation lke void so we return 
   /*public static int bc(int n, int r){
    int fact = 1;
    for (int i =1; i<=n; i++){
        fact = fact*i;

    }
    int cat = 1;
    for (int i = 1; i <= r; i++){
        cat = cat*i;
    }
    
    int net = 1;
    for(int i = 1; i <= n-r; i++){
        net = net*i;
    }
    int ncr = fact/(cat*net);
    return ncr;
}
 public static void main(String args[]){

 
 System.out.println(bc(5,2));*/
 // mam version of code with optimal approach
 public static int factorial( int n){
    int fact = 1;
    for(int i = 1; i <=n; i++){
        fact = fact*i;
    }
 return fact;
}
 public static int bc(int n, int r){
    int fact_n = factorial(n);
    int fact_r = factorial(r);    
    int fact_nmr = factorial(n-r);// you see in upper our condition is coloure meab when we change our n or nmr so it change in factorial function
    // that type of function called as helper functn who help other function
    int bc = fact_n / (fact_r * fact_nmr);
    return bc;
 }
 /*public static int sum(int a , int b){
    return a+b;
 }
 public static int sum(int a, int b ,int c){
 return a+b+c;
 }*/
 public static int sum(int a , int b){
    return a+b;
 }
 public static float sum(float a, float b){
    return a+b;
 }
 //check if a number is prime or not 
 //only for n<=2;
 public static boolean isPrime(int n){
    if (n==2){//edge case mean if this excute thean our code is not execute next code 
        return true;
    }
    boolean isPrime= true;// we initialise here our every value is prime hum man ke cahlte hai our every num is prime;
    for(int i = 2; i < n-1; i++){
        if(n % i == 0){
            isPrime = false;
            break;//or return isPrime; both are same or return false; annd in last return true;
        }
            
    }
return isPrime;
 }
 // optimised method of prime number
 /*public static boolean isPrime(int n){
    if (n<=2){
        return true;
    }
   //why we dont use this line int isPrime = true;
    for(int i = 2; i < Math.sqrt(n); i++){
        if (n % i==0){
            return false;
        }

    }
    return true;
 }*/

    //print all prime numbe in a range n = 10;
    //1. create a void function beacuse we only print our range prime value
    //2. start a loop and call helper function is prime
    //3. if helper function is true then return prime another return not prime
    /*public static void Primeinrange(int n){
        // why we not use here edge case
        
        for (int i = 2; i<= n; i++){
           if(isPrime(i)){
            System.out.print(i+" ");
           } 

        }
        System.out.println();
    }
    public static void main(String args[]){
      Primeinrange(20);*/
      /*public static void binarytodecimal(int binNum){
        int mynumber = binNum;//beacuse we change in ur decimal number 
        int pow = 0;
        int decNum = 0;
        while(binNum > 0){
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int)Math.pow(2,pow));
            pow ++;
            binNum = binNum/10;
                   
        }
        System.out.println(mynumber + "="+decNum);
      }*/

        // CONVERT FROM decimal to binary;
        public static void dectobin(int n){
            int myNum = n;
            int pow = 0; 
            int binNum = 0;
            while( n > 0){
                int rem = n%2;
                binNum = binNum + (rem*(int)Math.pow(10,pow));
                pow++;
                n = n/2;//quetsion nikal raha hai yaha per

            }
            System.out.println(myNum + binNum);
        }

    public static void main(String args[]){

    dectobin(12);
 } 
}  


    
      


    

