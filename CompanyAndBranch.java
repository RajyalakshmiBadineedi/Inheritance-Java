class Company{
String companyName="TCS";
int employees=50000;
void displayCompany(){
//System.out.println("Company Name :"+ companyName);
 // System.out.println("Employee :"+employees);
}
}
class Branch extends Company{
String companyName="Infosys";
int employees=20000;
void displayBranch(){
    System.out.println("Company Name :"+ companyName);
     System.out.println("Company Name :"+ super.companyName);
   System.out.println("Employee :"+employees);
   System.out.println("Employee :"+ super.employees);
}
}
public class CompanyAndBranch {
    public static void main(String[] args) {
      Branch b=new Branch();
       b.displayCompany();
      b.displayBranch();
     
    }
}
