//1. Default constructor
public class Main
{
    int roll;
        String name;
    Main(){
        
       System.out.print(roll+" "+name);
    }
	public static void main(String[] args) {
		Main obj=new Main();
	}
}
//2. Parameterised constructor
import java.util.*;
public class Main
{
    int roll;
        String name;
    Main(int r,String n)
    {
        this.roll=r;
        this.name=n;
        System.out.print(roll+" "+name);
        
       
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int r=sc.nextInt();
	    String n=sc.nextLine();
		Main obj1=new Main(r,n);
	}
}
//3.Copy Constructor
import java.util.*;
public class Main
{
    int roll;
        String name;
    Main(int r,String n)
    {
        this.roll=r;
        this.name=n;
    }
    Main(Main obj1){
        obj1.roll=9;
        obj1.name="abcd";
    }
    void display(){
        System.out.print(roll+" "+name);
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int r=sc.nextInt();
	    String n=sc.nextLine();
		Main obj1=new Main(r,n);
		Main obj2=new Main(obj1);
	obj1.display();
	}
}
//4.Area of Rectangle
import java.util.*;
public class Main
{
    int length;
    int  breadth;
    Main(int l,int b)
    {
        this.length=l;
        this.breadth=b;
    }
    void area(){
        System.out.println(length*breadth);
    }
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int l=sc.nextInt();
	    int b=sc.nextInt();
		Main obj1=new Main(l,b);
		obj1.area();
	}
}
// 5.Perfect Square
import java.util.*;
public class Main
{
    void ps(){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=0;
        for(int i=1;i<n/2;i++){
            if(i*i==n){
                x=1;
                System.out.print("Perfect square");
                break;
            }}
            if(x==0){
                System.out.print("Not a Perfect square");
            }
        
    }
    
	public static void main(String[] args) {
	Main obj=new Main();
	obj.ps();
	}
}
//6.Perfect Cube
import java.util.*;
public class Main
{
    void ps(int n){
        
        int x=0;
        for(int i=1;i*i*i<=n;i++){
            if(i*i*i==n){
                x=1;
                System.out.print("Perfect cube");
                break;
            }}
            if(x==0){
                System.out.print("Not a Perfect cube");
            }
        
    }
    
	public static void main(String[] args) {
	Main obj=new Main();
	Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
	obj.ps(num);
	}
}


