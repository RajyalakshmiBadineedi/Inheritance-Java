class BankAccount{
long accountNumber;
String accountHolder;
double balance;
BankAccount(long accountNumber,String accountHolder,double balance){
    this.accountNumber=accountNumber;
    this.accountHolder=accountHolder;
    this.balance=balance;
}
void displayAvvountDetails(){

    System.out.println("Account Number :"+accountNumber);
     System.out.println("Account Holder :"+accountHolder);
      System.out.println("Balance :"+balance);
}
}
class SavingAccount extends BankAccount{
    double interestRate;
    SavingAccount(long accountNumber,String accountHolder,double balance,double interestRate){
        super(accountNumber,accountHolder,balance);
        this.interestRate=interestRate;
    }
    void savingDeails(){
        System.out.println("Interest Rate :"+interestRate);
    }

}
class CurrentAccount extends BankAccount{
double overdraftLimit;
CurrentAccount(long accountNumber,String accountHolder,double balance,double overdraftLimit){
    super(accountNumber,accountHolder,balance);
    this.overdraftLimit=overdraftLimit;
}
void currentDetails(){
    System.out.println("Overdraft limit :"+overdraftLimit);
}
}
public class BankAccountManagement {
   public static void main(String[] args) {
    SavingAccount s=new SavingAccount(123456, "Lakshmi", 50000.00, 5.5);
    s.displayAvvountDetails();
    s.savingDeails();
    System.out.println();
    CurrentAccount c=new CurrentAccount(987654, "Saidu", 100000.00, 25000.00);
    c.displayAvvountDetails();
    c.currentDetails();
   } 
}
