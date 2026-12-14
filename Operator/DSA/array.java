package DSA;
import java.util.*;

public class array {
    public static void main(String args[]){
        //int marks[]=new int [50];// array don't change in runtime so change it before
        //int numbers[] = {1,2,3};
        //String akash[] = {"akash"};
        int marks[] = new int[100];
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number:");
        marks[0]=sc.nextInt();
        marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();

        
        System.out.println("physics"+ "="+marks[0]);
        System.out.println("chemistry"+"="+marks[1]);
        System.out.println("math"+"="+marks[2]);

        //we also update our marks 
        marks[2]=100;//marks[2]+1;
        System.out.println("math"+"="+marks[2]);

        


    }
    
}
