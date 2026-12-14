package HEAP;
import java.util.*;
public class howCompareObject 
{
    public static class Student implements Comparable<Student>// function overriding;
    {
        String name;
        int rank;

        public Student(String name, int rank)
        {
            this.name = name;// this.name || s1.name both are the same means this is object of the name so this keyword use for oby
            this.rank = rank;
        }
        // here overriding and learn about overriding;

        @Override
        public int compareTo(Student s2)
        {
            return this.rank - s2.rank;
        }

    }
    public static void main(String args[])
    {
        PriorityQueue<Student> pq = new PriorityQueue<>(Comparator.reverseOrder());

        pq.add(new Student("A",4));
        pq.add(new Student("B",5));
        pq.add(new Student("C",2));
        pq.add(new Student("D",12));
        
        
        while(!pq.isEmpty())
        {
            System.out.println(pq.peek().name+" ->"+pq.peek().rank);   
            pq.remove();   
        }
    }
    
}
