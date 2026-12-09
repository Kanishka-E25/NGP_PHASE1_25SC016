//1.By using sequence character
class main{
    public static void main(String args[]){
        System.out.println("NGP \"CS\" batch");
    }
}
//2.Scanner
import java.util.*;
class main1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println(a%10);
    }
}
//3.float using format specifier
import java.util.*;
class main2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float f=sc.nextFloat();
        System.out.printf("%.2f",f);
    }
}
//4.getting single character as input
import java.util.*;
class main3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        System.out.print(ch);
    }
}
//5.equal or not
import java.util.*;
class main4{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a==0)
        System.out.println("Equal");
        else
        System.out.println("Not Equal");
    }
}
//6.greatest of two numbers
import java.util.*;
class main5{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a>b)
        System.out.println(a+" is Greater");
        else
        System.out.println(b+" is Greater");
        
    }
}
//7.Positive or Negative or Zero
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>0)
        System.out.println(a+"  Positive");
        else if(a<0)
        System.out.println(a+" Negative");
        else
        System.out.println(a+" Zero");
        
    }
}
//8.Divisible by 3
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>0)
        System.out.println(a+"  Positive");
        else if(a<0)
        System.out.println(a+" Negative");
        else
        System.out.println(a+" Zero");
        
    }
}
//9.Divisible by 5 and 3
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a%3==0)
            System.out.print("Hi");
        if(a%5==0){
            
            System.out.print("Hello");
        }
        
    }
}
//10.Leap year or not

import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if(year%400==0||(year%4==0&&year%100!=0))
            System.out.println("LEAP YEAR");
       
        else{
            System.out.println("NOT A LEAP YEAR");
        }
        
    }
}
//11 Electricity bill
1 to 100- Rs. 10/unit
100 to 200-Rs. 15/unit
200 to 300-Rs. 20/unit
above 300 units-Rs. 25/unit
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int units=sc.nextInt();
        if(units<=100)
            System.out.println(units*10);
        else if(units<=200)
            System.out.println(1000+(units-100)*15);
        else if(units<=300)
            System.out.println(2500+(units-200)*20);
        else
            System.out.println(4500+(units-300)*25);
        
        
    }
}
