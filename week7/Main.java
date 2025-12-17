package week7;

public class Main
{
   public static void main(String[] args){
       House h1= new House(); // objects
       h1.color="red";
       h1.doors= 4;
       h1.floors= 5;
       h1.opendoor();
       
       System.out.println(h1.color);
       System.out.println(h1.doors);
       System.out.println(h1.floors);
       House h2= new House();
       h2.color="blue";
       h2.doors= 2;
       h2.floors= 4;
       h2.opendoor();
       
       System.out.println(h2.color);
       System.out.println(h2.doors);
       System.out.println(h2.floors);
       
       
       
       Student s1= new Student();
       s1.name="Akhilesh";
       s1.age=21;
       s1.collegeID=106;
       System.out.println(s1.name);
       System.out.println(s1.age);
       System.out.println(s1.collegeID);
       
       
   }
}
