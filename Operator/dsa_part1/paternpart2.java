package dsa_part1;

public class paternpart2 {
/* 
   
(1,1)(1,2)    (1,n)
    *  *  *  *  *     1. tot lines = outer loop;
    *           *         for(1 to 4)
    *           *     2. innier loop what we print in inner loop 
    *  *  *  *  *        boundary = row = (1,4)
                         boundary = coloumn = (1,5) where this is true we simply start print our star;
    
*/
public static void hollow_rectangle(int totrows,  int totcols){
    for ( int i = 1; i<=totrows; i++){
        for (int j = 1; j<=totcols;/*he runs this condotion is tuue and print * until if statement is true; */j++){
            if ( i == 1|| i== totrows || j == 1|| j == totcols ){//boundaries condition; where the condition give true there he print a star
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
        System.out.println();// for next line;
    }

}
/*  
           *    1. visual as a matrix:
        *  *    2. space + star:
     *  *  *
  *  *  *  *
  
*/

public static void pyramid(int n){// we use a single number n because in pyramid n defined sz of line and how much rows
    for (int i = 1; i<=n; i++){
        for(int j=1; j<=n-i; j++){//space
            System.out.print(" ");
        }//one mistakes if you close{}  before 2 j nested loop was start so your loop run correct othrwise if you close after 2 loop it bcomes an infinte loop : {}
            for( int j=1; j<=i; j++){
                System.out.print("*");
            }
        
        System.out.println();
    }
    

}

/* 
     12345    1 . use n-i+1; inverted half pyramid ;
     1234
     123
     12
     1
*/
public static void inverted(int n){
    for (int i = 1; i<=n; i++){
        for (int j = 1; j<=n-i+1; j++){
            System.out.print(j+"");
        }
        //for (int j = n-i+1;j<=n;j++){
           // System.out.print(" ");
       // } 
        System.out.println();  
     }
}
/*1    floyds triangle
  23
  456
  78910
  1112131415
  
  */
public static void pattern(int n){
    int count = 1;
    for(int i=1;i<n;i++){
        for( int j = 1; j<=i; j++){
            System.out.print(count+" ");
            count++;
        }
            
        
        System.out.println();
    }
}
/* 0-1 traingle;
1
01
101
0101
10101
*/ 
public static void triangle(int n){
    for(int i = 1; i <=n ; i++){
        for (int j = 1; j<=i; j++){
            if((i+j) % 2 == 0){// evertime when you use two nmber tehn use paralysis
                System.out.print("1");

            }else{
                System.out.print("0");
            }
        }
        System.out.println();
    }

}

/*
butterfly pattern
*      *
**    **
***  ***
******** 1. from here can we say down part is a mirror part of upper part so if we solve upper part then also solve down part
******** 1. our outer loop start from o to n 
***  *** 2. in inner loop we print satrs(i) + spaces(2*(n-1)) + stars(i) this is our first half and second half is reverse
**    ** means outer loop reun from n to 1 and inner loop logic is same;
*      *  

*/
public static void butterfly(int n){
    for(int i = 1; i<=n;i++){
        //stars=1
        for(int j = 1;j<=i;j++ ){
            System.out.print("*");
        }
        //space 2*n-1;
        for(int j =0 ; j<= 2*(n-i); j++){
            System.out.print(" ");
        }
        //star=i
        for(int j= 1; j<=i; j++){
            System.out.print("*");
        }
        System.out.println();
    }
    //2nd HALF
    for(int i = n; i>= 1; i--){
        for(int j = 1;j<=i;j++ ){
            System.out.print("*");
        }
        //space 2*n-1;
        for(int j =0 ; j<= 2*(n-i); j++){
            System.out.print(" ");
        }
        //star=i
        for(int j= 1; j<=i; j++){
            System.out.print("*");
        }
        System.out.println();
    }

}
// solid rhombus
//hollow rhombus see in something both 3 pattern
//diamond pattern same as butterfly pattern


//practice palindrome pattern;

/*1
121
12321
1234321
123454321*/
public static void palindrome(int n){
    for(int i=1; i <= n ; i++){
        for (int j = 1; j<=i; j++){
            System.out.print(j);
        }for (int k = i-1; k>=1; k--){// everytime you have  two mistakes 
                System.out.print(k);  //1. k>=1 this is for infinte loop 
            //2. you not close the j loop so you loop run wrong output
        }
        System.out.println();
    }
}
/*do this by yourself
5
545
54345
5432345
543212345
*/
/*

1
212
32123
4321234
543212345
slove by itself before run one dry use dry run for more clarity and avoid infinu=ite loop*/ 
public static void main( String args[]){
    palindrome(4);// why here give error when i want wannt to call with s.o.p;
}   
}

