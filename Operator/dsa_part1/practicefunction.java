package dsa_part1;

public class practicefunction {
   /*  public static int averageof3numbers(int a , int b , int c){
        int average = a+b+c/3;
        return average;
         
    }
   public static int averaeg( int n){
    int a = 4; 
    int b =5;
    int c = 8;
    int average=(a+b+c)/n;
    return average;
   }
    
    
        public static boolean isEven(int n){
           // int isEven = true;
           boolean isEven = true;
           if (n % 2 == 0){
            return true;
           }else{
            return false;
           }

        }

        public static void testprogram(){
            

        } */    
        
            
        
        
    
// in interviews fro palindrome use half-palindrome concept for better approach
        
            public static int Palindrome(int n){
            
            int original = n;
            int palind = 0;
            while(n>0){
             int lastdigit = n % 10;//121 % 10 = 1 , 120
             palind  =  palind*10 + lastdigit;
             //n/10; if you write n / 10 he only gives you divided not store anywhere so for store use=/
            n /= 10;//120/10 = 12;

        }
        if (original== palind){
            System.out.println("the number is palindrome:"+n);

        }else{
            System.out.println("the number is not palindrome:" + n);
        }
        return palind;// why we here witten plaind
            
        }
        public static int sumofdigits(int n){
            int sum = 0;
            int lastdigit = 0;
            while (n>0){
                lastdigit = n%10;// n= 103%10 = 3;
                sum += lastdigit;// 0 = 3 sum store here 3;
                // now question where we divide our question show he make a new n; we divide in the loop because we dont see when loop end then we start divide this is wrong approach 
                n/=10;
            }
            System.out.print("your sum of digits is:");
         
            //return lastdigit;mean you writen only last number of int so return those value where store you answer like sum;
              return sum;
        }
        public static void main(String args[]){
            System.out.println(sumofdigits(454));
        }
}
