class GFather{
    void gen1(){
        System.out.println("Silver");
    }
}
class Father extends GFather{
    void gen2(){
        System.out.println("Gold");
    }
}
public class Main{
    public static void main(String[] args){
        Father f=new Father();
        f.gen1();
        f.gen2();
    }
}
// Bank details
class BankAccount
{
    private String accountHolder;
    private double balance;
    BankAccount(String name,double balance)
    {
        this.accountHolder=name;
        if(balance>=0)
        this.balance=balance;
    }
    public String getAccountHolder()
    {
        return accountHolder;
    }
    public double getBalance()
    {
        return balance;
    }
    public void deposit (double amount)
    {
        if(amount>0)
        {
            balance=balance+amount;
            System.out.println("Amount deposited");
        }
        else 
        System.out.println("Invalid deposit amount");
    }
    public void withdraw(double amount )
    {
        if(amount>0 && amount <=balance)
        {
            balance =balance -amount;
            System.out.println("Withdraw successful");
        }
        else 
        System.out.print("insufficient balance or Invalid amount");
    }
}
class Main 
{
    public static void main (String[] args) {
        BankAccount obj=new BankAccount("xyz",5000);
        System.out.println(obj.getAccountHolder());
        System.out.println(obj.getBalance());
        obj.deposit(2000);
        System.out.println("Balance after deposit"+obj.getBalance());
        obj.withdraw(1500);
        System.out.println("Balance after withdraw "+obj.getBalance());
    }
}
