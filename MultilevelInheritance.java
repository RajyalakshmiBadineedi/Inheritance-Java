class Employe{
int employeeid;
String employeeName;
Employe(int employeeid,String employeeName){
 this.employeeid=employeeid;
 this.employeeName=employeeName;
}
void displayEmploye(){
    System.out.println("employeid :"+employeeid);
     System.out.println("employeName :"+employeeName);
}
}
class Developer extends Employe{
    String PLanguage;
    Developer(int employeeid,String employeeName,String PLanguage){
        super( employeeid, employeeName);
        this.PLanguage=PLanguage;
    }
   void  displayDeveloper(){
     System.out.println("Programming Language :"+PLanguage);
    }
}
class SeniorDeveloper extends Developer{
    int salary;
    int experience;
    SeniorDeveloper(int employeeid,String employeeName,String PLanguage,int salary,int experience){
        super(employeeid,employeeName,PLanguage);
        this.salary=salary;
        this.experience=experience;
    }
    void displaySeniorDeveloper(){
        System.out.println("experience :"+experience);
        System.out.println("salary :"+salary);
       
    }
}
public class MultilevelInheritance {
    public static void main(String[] args){ 
       SeniorDeveloper s=new SeniorDeveloper(101, "Raji", "java", 80000, 2) ;
       s.displayEmploye();
       s.displayDeveloper();
       s.displaySeniorDeveloper();
    }
}

