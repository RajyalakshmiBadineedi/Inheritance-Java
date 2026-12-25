class Person{
    void DisplayDetails(String Name,int age){
       
        System.out.println("Name :"+Name);
      System.out.println("Age :"+age);
    }
}
    class Student extends Person{
         String Department;
     void StudentDetails(String RollNumber){
   System.out.println("RollNumber: "+RollNumber);
    }
    }

public class PersonAndStudent {
public static void main(String[] args) {
    {
 Student s;
 s=new Student();
 s.DisplayDetails("Raji",20);
 s.StudentDetails("23ND1A05A1");
    }
} 
}
