//1. polymorphism using method overloading with diff no of parameters
import java.util.*;
class Main{
    void add(int a,int b){
        System.out.println(a+b);
    }
    void add(int a,int b,int c){
        System.out.println(a+b+c);
    }
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
        Main m=new Main();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
m.add(a,b);
        m.add(a,b,c);
    }
}
//2. Different types of parameters
import java.util.*;
class Main{
    void add(int a,float b){
        System.out.println(a+b);
    }
    void add(double c,char d){
        System.out.println(c+d);
    }
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
        Main m=new Main();
        int a=sc.nextInt();
        float b=sc.nextFloat();
        double c=sc.nextDouble();
        char d=sc.next().charAt(0);
m.add(a,b);
        m.add(c,d);
    }
}
//3.Different order of parameters
import java.util.*;
class Main{
    void add(int a,char b){
        System.out.println(a+b);
    }
    void add(char a,int b){
        System.out.println(a+b);
    }
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
        Main m=new Main();
        int a=sc.nextInt();
        char d=sc.next().charAt(0);
m.add(a,d);
        m.add(d,a);
    }
}
//4.Student details
import java.util.*;
class Student{
    String name;
    int regno;
    Student(String a,int b){
        this.name=a;
        this.regno=b;
    }
    void total(int a,int b){
        System.out.println("Total :" +(a+b));
    }
    void total(int a,int b,int c){
        System.out.println("Total :" +(a+b+c));
    }
    void total(int a,int b,int c,int d){
        System.out.println("Total: "+(a+b+c+d));
    }
    void display(){
        System.out.println("-----Student Details-----\nName: "+name+"\nRegister Number: "+regno);
    }
}
class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Student Name:");
        String name=sc.nextLine();
        System.out.println("Enter Student register number");
       int regno=sc.nextInt();
       Student s=new Student(name,regno);
        System.out.println("Enter number of marks");
        int n=sc.nextInt();
        int mark[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter mark "+(i+1));
            mark[i]=sc.nextInt();
            
        }
        s.display();
        switch(n){
            case 2:
                s.total(mark[0],mark[1]);
                break;
            case 3:
                s.total(mark[0],mark[1],mark[2]);
                break;
            case 4:
                s.total(mark[0],mark[1],mark[2],mark[3]);
                break;
            default:
            System.out.println("Invaid Input");
            break;
        }
        
    }
}
//5.Method overriding 
import java.util.*;
class Payment{
    void pay(){
        System.out.println("Payment should be processed by bank");
        
    }
}
class gpay extends Payment{
    void pay(){
        System.out.println("Payment needs PIN");
    }
}
class Creditcard extends Payment{
    void pay(){
        System.out.println("Process through bank");
    }
}
class Main{
    public static void main(String args[]){
        Payment g=new gpay();
        g.pay();
        Payment c=new Creditcard();
        c.pay();
        
    }
}
//6.Abstract class
import java.util.*;
abstract class vehicle{
    abstract void start();
}
class car extends vehicle{
    void start(){
        System.out.println("Car starts by using key");
    }
}
class bike extends vehicle{
    void star(){
        System.out.println("Bike starts by self start");
    }
}
class Main{
    public static void main(String[] args){
        car c=new car();
        bike b=new bike();
        c.start();
        b.start();
    }
}
//7. Interface
import java.util.*;
interface Camera{
    void photo();
}
interface Mic{
    void sound();
}
class vivo implements Camera,Mic{
    public void photo(){
        System.out.println("Picture quality is good");
    }
    public void sound(){
        System.out.println("Sound quality is good");
    }
}
class Main{
    public static void main(String[] args){
        vivo v=new vivo();
        v.photo();
        v.sound();
    }
}
//8.Interface scenario based
import java.util.*;
interface Payment{
     void pay(double amount);
}
class googlepay implements Payment{
    public void pay(double amount){
        System.out.println("The amount paid using gpay is "+amount);
    }
}
class creditcard implements Payment{
    public void pay(double amount){
        System.out.println("The amount paid using credit card is "+amount);
    }
}
class Main{
    public static void main(String args[]){
       creditcard c=new creditcard();
       googlepay g=new googlepay();
       c.pay(89999.000);
       g.pay(789999.00);
    }
}
