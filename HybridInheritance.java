class Persons{
String name;
int age;
Persons(String name,int age){ 
    this.name=name;
    this.age=age;
}
void displayPerson(){
    System.out.println("Name :"+name);
     System.out.println("Age:"+age);
}
}
class Students extends Persons{
int rollNumber;
String Course;
Students(String name,int age,int rollNumber,String Course){
    super(name,age );
    this.rollNumber=rollNumber;
    this.Course=Course;
}
void displayStudent(){
    System.out.println("Roll Number :"+rollNumber);
    System.out.println("Course :"+Course);
}
}
class Professor extends Persons{
 int employeeId;
 String subject;
 Professor(String name,int age,int employeeId,String Subject){
   super(name,age );
   this.employeeId=employeeId;
   this.subject=Subject; 
 }
  void displayProfessor(){
    System.out.println("Employee Id :"+employeeId);
     System.out.println("Subject :"+subject);
  }
}
class ResearchStudent extends Students{
String researchTopic;
ResearchStudent(String name,int age,int rollNumber,String Course,String researchTopic){
   super(name,age, rollNumber,Course);
   this.researchTopic=researchTopic;
}
void displayResearchStudent(){
    System.out.println("Research Topic :"+researchTopic);
}
}
public class HybridInheritance {
   public static void main(String[] args) {
   System.out.println("...............PROFESSOR DETAILS............");
    Professor p=new Professor("Ravi", 40, 501, "Java");
    p.displayPerson();
    p.displayProfessor();
   

   System.out.println("...........RESEARCH STUDENT DETAILS............");
   ResearchStudent s=new ResearchStudent ("Raji", 21, 101, "CSE","ArtificialIntelligence");
   s.displayPerson();
   s.displayStudent();
   s.displayResearchStudent();
 
   } 
}
