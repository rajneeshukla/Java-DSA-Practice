package DSA;
// here we can store the package of out folder where we can work now like we can work on that time on dsa folder so if we
// dont mention this line we have a error name the working package is not installed :
public class recursiom2 {
    public static void main(String args[]){
        //String str="appnacollege";
        //removeDuplicates(str,0,new StringBuilder(""),new boolean[26]);
     //System.out.println(freindPairing(4));
    printBinStrings(3,0,"");
    }
    public static int tilingProblem(int n){//2 x n(floor size)
        //base case
        if( n==0||n==1){
            return 1;

        }
         
        //work kaam = choice lena hai verticcal ya fhir horizontal
        // vertical choice
        int fnm1 = tilingProblem(n-1);


        // horizontal
        int fnm2 = tilingProblem(n-2);
        int totalways = fnm1+fnm2;
        return totalways;

    }
    // remove duplicates from string"appnna college":
    public static void removeDuplicates(String str, int idx, StringBuilder newstr, boolean map){
        if (idx ==str.length()){
            System.out.println(newstr);
            return;
        }
        //kaam
        char currChar = str.charAt(idx);
        //if(map[currChar-'a']== true){
            removeDuplicates(str,idx+1,newstr.append(currChar),map);

        }
    
     
    public static int freindPairing(int n){
        if(n==1||n==2){
            return n;
        }
        //choice
        //single
        int fnm1=freindPairing(n-1);
        // pair
        int fnm2=freindPairing(n-2);
        int pairWays=(n-1)*fnm2;
        //total ways
        int totalways = fnm1 + pairWays;
        return pairWays;
        //return freindPairing(n-1)+(n-2)*freindPairing(n-2); we also this single for the entire cosde after the  base case ends :

    }
    public static void printBinStrings(int n, int lastPlace,String str){
        // base case 
        if(n==0){
            System.out.println(str);
            return;
        }

        //kaam 
        printBinStrings(n-1,0,str+"0");

        if(lastPlace == 0){
            printBinStrings(n-1,0,str+"1");
            // sit 0 on the chair n
            //printBinStrings(n-1,0,str.append("0"));
            //printBinStrings(n-1,1,str.append("1"));
        //}else{
            //printBinStrings(n-1,0,str.append("0"));
            // we just want to write onlt if condition not the entire condition because we know the last digit is evertime 0
            
        }
    }


    }

