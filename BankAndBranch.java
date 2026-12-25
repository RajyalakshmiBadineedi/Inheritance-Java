class Bank{
String bankName;
double interestRate;
Bank(String bankName,double interestRate){
    this.bankName=bankName;
    this.interestRate =interestRate;
}
void  displayInterest(){
    System.out.println("Bank Name :"+bankName);
     System.out.println("Bank Interest Rate :"+interestRate+" % ");
}
}
class SBI extends Bank{
    double sbiInterestRate;
    SBI(String bankName,double interestRate,double sbiInterestRate){
        super(bankName,interestRate);
        this.sbiInterestRate=sbiInterestRate;
    }
   @Override
   void displayInterest() {
       super.displayInterest();
       System.out.println();
       System.out.println("SBI Special Interest Rate :"+sbiInterestRate+"%");
   }
}
public class BankAndBranch {
    public static void main(String[] args) {
    SBI s=new SBI("SBI", 4.0, 6.6);
    s.displayInterest();    
    }
}
