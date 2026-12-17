//1.SINGLE INHERITANCE
class grandfather{
    void gen1(){
       System.out.println("SILVER");
    }
}class father extends grandfather{
    void gen2(){
        System.out.println("GOLD");
    }
}
public class Main
{
public static void main(String[] args) {
  father f=new father();
  f.gen2();
  f.gen1();
}
}
//2.MULTILEVEL INHERITANE
class grandfather{
    void gen1(){
       System.out.println("SILVER");
    }
}class father extends grandfather{
    void gen2(){
        System.out.println("GOLD");
    }
}class son extends father{
    void gen3(){
        System.out.println("DIAMOND");
    }
}
public class Main
{
public static void main(String[] args) {
 System.out.println("****Multilevel Inheritance****");
 System.out.println("Son properties");
 son s=new son();
 s.gen3();
 s.gen2();
 s.gen1();
 System.out.println("Father properties");
 father f=new father();
 f.gen2();
 f.gen1();
 System.out.println("Grandfather properties");
 grandfather g=new grandfather();
 g.gen1();
 
}
}
//3.hiearchical properties
class father{
    void gen1(){
       System.out.println("GOLD");
    }
}class son extends father{
    void gen11(){
        System.out.println("DIAMOND");
    }
}class daughter extends father{
    void gen12(){
        System.out.println("PLATINIUM");
    }
}
public class Main
{
public static void main(String[] args) {
 System.out.println("****HIEARCHICAL Inheritance****");
 System.out.println("daughter properties");
 daughter d=new daughter();
 d.gen12();
 d.gen1();
 System.out.println("son properties");
 son s=new son();
 s.gen11();
 s.gen1();
 System.out.println("father properties");
 father f=new father();
 
 f.gen1();
 
}
}
//4.bank account program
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



//5. FINAL CLASS
final class A{
    void display1()
    {
        System.out.println("Class A");
    }
}
class B extends A{
    void display2()
    {
        System.out.println("Class B");
    }
}
class Main{
    public static void main (String[] args) {
        B obj=new B();
        obj.display2();
        obj.display1();
        A obj1=new A();
        obj1.display1();
    }
}

//ERROR:
Main.java:7: error: cannot inherit from final A
class B extends A{
                ^
1 error


//6. FINAL METHOD
class A{
    final void display()
    {
        System.out.println("Class A");
    }
}
class B extends A{
    void display()
    {
        System.out.println("Class B");
    }
}
class Main{
    public static void main (String[] args) {
        B obj=new B();
        obj.display();
        obj.display();
        A obj1=new A();
        obj1.display();
    }
}

//ERROR
Main.java:8: error: display() in B cannot override display() in A
    void display()
         ^
  overridden method is final
1 error


// 7.FINAL VARIABLE
class A{
    void display1()
    {
        System.out.println("Class A");
    }
}
class B extends A{
    void display2()
    {
        System.out.println("Class B");
    }
}
class Main{
    public static void main (String[] args) {
       final int a=20;
       a=30;
       System.out.println(a);
    }
}



//ERROR
Main.java:16: error: cannot assign a value to final variable a
       a=30;
       ^
1 error
