package DSA;

public class oops {
    public static void main(String args[]){
        /*Pen p1 = new Pen();//we have created an object name with pen
        p1.setColor("blue");
        //p1.color="yellow " this is also correct means we call direct our function or properties
        System.out.println(p1.getColor());
        p1.setTip(4);
        System.out.println(p1.getTip());//we  call here our properties not properties means inside the class  
        BankAccount myacc = new BankAccount();
        myacc.userName  = "Rajneesh shukla";
        System.out.println(myacc.userName);
        myacc.setPassword(123);*/
        //Fish shark = new Fish();
        //shark.eat();
        /*Calculator C = new Calculator();
        
        System.out.println(C.sum(1,2));
        System.out.println(C.sum(1.2f,2.3f));
        System.out.println(C.sum(1,2,5));
        */
       /*Horse h = new Horse();
       h.eat();
       h.walk();
       chicken ch=new chicken();
       ch.eat();
       ch.walk();*/
       /*Students s1 = new Students();
       s1.schoolname = "ldsc";
       Students s2= new Students();
       System.out.println(s2.schoolname);// when we code run here print s2 school name vbecause we make a static keyword
       // as you see without declare s2 we call and print s2:*/ 
       Horses h1 = new Horses();
       System.out.println(h1.color);
        
    }
    
}

class Pen{
    private String color;
    private int tip;
    //this is our setter
    String getColor(){
        return this.color;
    }
    int getTip(){
        return this.tip;//mean we call our tip properties of this fuction : because in many times we have more tip properties so 
        //can if we wmant 1tip but the function not know the exact tip so we use this infront of our varible  so we can use this fuction and change only inside the function tip only by using
        //this keyword:
    }

    void setColor(String newColor){
        color=newColor;
       
    }
    void setTip(int newTip){
        tip = newTip;
    }
}
class BankAccount{
    public String userName;
    private int password ;
    public void setPassword(int pwd){//we create a inside function for change our password
        password = pwd;    
    }
}   
class Student {
    String name;
    int rollno;
    int marks[];
    Student(String name){
        this.name=name;
    }
    Student ( int rollno){
       this.rollno = rollno;
    }
 

// example of deep copy 
Student (Student s1){
    marks = new int[3];
    this.name = s1.name;
    this.rollno = s1.rollno;
    for(int i = 0; i<marks.length;i++){
        this.marks[i]=s1.marks[3];
    }
}
}
// destructor
// inheritance in java with mam and sir just kidding
//base class:
class Animals{
    String  color;
    
    void eat(){
     System.out.println("eats");
    
    }
    void breathe(){
        System.out.println("breathe");
    }

}
class Fish extends Animals{
    int fins;

    void swin(){
       System.out.println("swings");
    }
}
class Mannal{
    int leg;
}

class Mannmal extends Animals{
    String bread;

    }
    // function overloading
    class Calculator {
        
        int sum ( int a, int b, int c){
            return a+b;
        }
        float sum ( float a, float b){
            return a+b;
        }
        int sum ( int a, int b){
            return a+b;
        }
    }
    // funtion overriding:
    // abstract class:

    abstract class  Animal {//we also make here a constructor color ans pass every where and change something;
       void eat(){
          System.out.println("animals eats");
       }
         abstract void walk();//we simply ?// we use becauaw this is not depend on the class thid depends on the walk method
         // so thats the important of abstrat function animal only give an idea means animal haves some legs
        // for horse walk have different implement and for chicken have different implement  and work:

    }
    // we create here subclasses of abstract:
    class Horse extends Animal{
       void walk() {
       System.out.println("horse on 4 legs");
    }
    }
    class chicken extends Animal{
       void walk(){
       System.out.println("chickem on 2 legs");
       }
       }
     //  interface 

     interface Chessplayer{
        void moves();

     }
     class Queen implements Chessplayer{
        public void moves(){
            System.out.println("up,down,left,right,diagonal(in all 4 legs");

        }
     }
     class Rook implements Chessplayer{
        public void moves(){
            System.out.println("up,down,left,right,diagonal(in all");

        }
    }
    class king implements Chessplayer{
        public void moves(){
            System.out.println("up,down,left,right");

        }
     }
// static keyword
class Students{
    String name;
    int roll;
     
    static String schoolname;

    void setName(String name){
        this.name = name;
    }
    String getName(String name){
        return this.name;
    }
        
    }
   //super keyword
   class Anima{
    String color;
    Anima(){
        System.out.println("constructpor is working..");
    }

   }
   class Horses extends Anima{
       Horses(){
        super.color = "brown";// first call the horse constructor then call the color properties by super
        System.out.println("Horse constructor");
       }
   }
   

       



