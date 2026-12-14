package DSA;
import java.util.*;

public class string {
    public static boolean ispalindrome(String str){
        for(int i=0;i<str.length()/2;i++){
           int n=str.length();
           if(str.charAt(0)!=str.charAt(n-1-i)){
            return false;
           }
        }
        return true;


    }
    public static float getshortestpath(String path){
        int x=0;
        int y=0;
        for (int i=0;i<path.length();i++){
            //int x=0;
            //int y=0;
            if('w'==path.charAt(i)){
                x--;
            }
            else if('s'==path.charAt(i)){
                y--;
            }
            else if('n'==path.charAt(i)){
                y++;
            }
            else{
                x++;
            }

        }
        
        int X2=x*x;
        int Y2=y*y;
        return(float)Math.sqrt(X2+Y2);
    }
    //time complexity is linear



// SUBSTRING:
public static String substring(String str,int start,int end){
    String substr= "";
    for (int i=start;i<end;i++){
        substr += str.charAt(i);
    }
     return substr;
}
    public static String touperCase(String str){
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        for(int i =1; i<str.length();i++){
            if(str.charAt(i) == ' ' && i<str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();

    }
    public static String compress(String str){
        String newStr="";
    
        for(int i = 0; i<str.length();i++){
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
                count++;
                i++;
                
            }
            newStr+=str.charAt(i);
            if(count>1){
                newStr += count.toString();
            }

        }
        return newStr;
    }
        


    
    




    public static void main(String args[]){
        /*String fruits[]={"apple","mango","banana"};
       
        String largest=fruits[0];
        for(int i=1; i<fruits.length;i++){
            if(largest.compareTo(fruits[i])<0){
                largest = fruits[i];
            
            }
        }
        System.out.println(largest);
        StringBuilder sb = new StringBuilder();
        for (char ch='a'; ch<='z';ch++){
            sb.append(ch);
        }
        System.out.println(sb.length());
        
        String ch = "hii i am shradha khapra";
        int char=[0];*/
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a string:");
        String str = sc.nextString();
        
        int count = 0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(0)== str.toLowercase(str(i)));


        }

    }
}

    

