package dsa_part1;
import java.util.*;

public class looppractice {
    //public static void printMultiplicationTable(int number){
        /*Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        for (int i =0; i<=10; i++){
            System.out.println(n+"*" + i + " =" + n*i);
        }
    }
    public static void main(String args[]) {
        //printMultiplicationTable(5);
        // question 1: How many times this code print Hello?
           for (int i = 0; i<5 ; i++){
            System.out.println("hello");
            i+=2;//2
        }*/
        // question 2: Write a program that read a set of integers,and then prints the 
        // the sum of even and odd?(2,4),(5,6) even sum = 12 ; odd sum = 5 ;
   /* Scanner sc = new Scanner(System.in);
    int number;
    int choice;
    int evensum = 0;
    int oddsum = 0;
    do {
        System.out.print("Enter the number:");
        number = sc.nextInt();
        
        if (number%2==0){
            evensum += number;
        }else{
            oddsum += number;

        }
        System.out.print("hi prees 2 for continue");
        choice  = sc.nextInt();
    }while(choice == 1);
        System.out.println("sumof even number:" + evensum);
        System.out.println("sumof odd number:" + oddsum);*/
        // write  a program to the factorial of any number entered by the user; 
        // factorial = n! = 1! = 1, 2! = 2*1!
        /*Scanner sc = new Scanner (System.in) ;
        int number ;
        int fact = 1;
        System.out.print("Enter a number:");
         number = sc.nextInt();
        for(int i = 1; i<number; i++){
            fact *=i;
        }
        System.out.println("factorial" + fact);*/
        //write a program to print the multiplcation table of a number n enter by the use
        //public  static void multiplication(int number){
        
       /*  Scanner sc = new Scanner (System.in);
        System.out.print("Enter a number n:");
        int n = sc.nextInt();
        int evenSum = 0;
        int oddSum = 0;
        for(int i = 0; i<n; i++){
            System.out.print("Enter the number:");
            int num = sc.nextInt();
            if ( num % 2 == 0){
                evenSum ++;
            }else{
                oddSum += num;
            }
        }
            System.out.println("the even number is :" + evenSum);
            System.out.println("the odd number is :" + oddSum);*/
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int multipliction = 1;
            for(int i = 0; i < 10; i++){
                System.out.println("n" + "*" + i +"=" + n*i );
                 

            }
            
        public static void main(String[] args){
                multiplication();

        } 
  
    
        }
    }



        
        





        

        
        
        
    
    
    


    

