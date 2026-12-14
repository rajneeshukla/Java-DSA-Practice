import java.util.*;
public class wordwithmeaning{
    // inheritance and overridding;
class Animal{
    void display(){
        System.out.println("animal is good");
    }
}
    class Dogs extends Animal{
        void display(){
            System.out.println("why dogs are good");
        }
    }
    
    // multiple inheritance
    interface birds{
        void fly();// this is a method without body means {}
    }
    interface dog{
        void eat();
    }
    class Eagle implements birds,dog{
        public void fly(){
            System.out.println("eagle are fly");

        }
        public void eat(){
            System.out.println("eagle eat");
        }
    }
    class base{
        int a;

    }
    class b extends base{
        int a;
        void access(){
            a=10;
            
            super.a=5;
            System.out.println(a);
            System.out.println(super.a);


        }

    }
    


    

public static void main(String args[]){
    wordwithmeaning obj=new wordwithmeaning();
    HashSet<String> h= new HashSet<String>();
    h.add("India");
    h.add("austrellia");
    System.out.println("String contain india:"+h.contains("India"));
    h.remove("austrellia");
    System.out.println("austrellia is removed");
    b f=obj.new b();
    f.access();


    


}
}




































    

