package dsa_part1;
import java.util.*;
public class pattern{
    public static void main(String[] args){
      /* 
      *
      **
      ***
      **** 
    for (int line = 1; line <= 4; line++){
        for (int star = 1; star <= line; star++){// nevr change inner loop cahnge outer loop size ;
            System.out.print("ram"+" ");// 1st line kaha tak calegi 1 tak ok to 1 tak kitna star print hoga 1 because the no.of line = no of star print
            // then again ln give us 2 then line = no of star print so print 2;
        }
       System.out.println();
    }*/
   /*
   
   ****
   ***
   **
   *
   
   int n = 4;
   for (int i = 1; i <= 4; i++){// we initial our outer loop same like previous question use star = n-n+1 for inner loop; 
    for (int j = 1; j <= (n-i+1); j++){// our condition  decide what print And how much print;
        System.out.print("*");

    }
    System.out.println();
   
}*/
/*1
12
123
1234*/
//int n = 4;
//for ( int i = 1; i <= 4; i++){
    //for( int j = 1; j <= i/*n if you write here n then in first line the loop run 4 time and print from 1 to 4 number si write i mens roop run the i initial time*/; j++){
        ///System.out.print(j);
    
    //}
    //System.out.println();
//}
/*int n = 4;
char ch = 'A';
for(int i = 1; i <= n; i++){
    for(int j = 1; j <= i;/* this is is 1 not condition i this is intial i same as here not use n if use n uor inner loop run n times so in 1st line print n value means 4 ; *///j++){
       //char ch = 'A'; what if create in inner loop variable can this is not updated 
       /*System.out.print(ch);
       ch++;
    }
    System.out.println();
}*/

// DAY 2 MEANS PATTERN LECTURE NUMBER 2 ??

// FUNCTION AND METODS: A BLOCK OF CODE/WORK WHO PERFORM A PARTICULAAR WORK SOO BASICALLY FUNTION IS A REUSABLE OF CODE IF WE WRITE ONCE A TIME


































































// PRACTCE QUESTION 
// Write a java program that takes a number n and counts how many pairs (i,j) have a sum equal to n where both i and j are 
// from 1 to n
/*Scanner sc= new Scanner(System.in);
System.out.print("Enter a number:");
int n = sc.nextInt();
int count = 0;
for (int i = 1 ; i <= n; i++){
    for(int j = 1; j <= n; j++){
        if(i+j == n){
            count++;
        }
    }
   // if i prinout here so our count print print after everry inner loop run and give in separate type count value 
   // for all ciubt value we printout outside the outer loop System.out.println(count);
   System.out.println(count);*/
}
    }
