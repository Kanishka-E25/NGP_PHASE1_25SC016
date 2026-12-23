//1. Tail Recursion
public class Main
{
    static void display(int n)
    {
        if(n > 0)
        {
            System.out.println(n);
            display(n - 1);
        }
    }

    public static void main(String[] args)
    {
        int n = 5;
        display(n);
    }
}
//2. Head Recursion
public class Main
{
    static void display(int n)
    {
        if(n > 0)
        {  display(n - 1);
            System.out.println(n);
           
        }
    }

    public static void main(String[] args)
    {
        int n = 5;
        display(n);
    }
}
//3. Sum of n natural numbers using recursion
import java.util.*;

public class Main {
    static int sum(int n) {
        if(n == 0)
            return 0;

        return n + sum(n - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int s = sum(n);

        System.out.println(s);
    }
}
//4. Factorial of given number
mport java.util.*;

public class Main {
    static int fact(int n) {
        if(n == 0||n==1)
            return 1;

        return n * fact(n-1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int s = fact(n);

        System.out.println(s);
    }
}
//5.Fibbonaci of a particular value
import java.util.*;

public class Main {
    static int fib(int n) {
        if(n == 0||n==1)
            return n;

        return fib(n-1) + fib(n-2);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

    

        System.out.println(fib(n));
    }
}
//6. For printing Fibonnaci series for n terms
import java.util.*;

public class Main {
    static int fib(int n) {
        if(n == 0||n==1)
            return n;

        return fib(n-1) + fib(n-2);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

    
        for(int i=0;i<=n;i++)
        System.out.print(fib(i)+" ");
    }
}
//7. Interview question
import java.util.*;

public class Main {
    static void fun(int n) {
        if(n == 0)
        return ;
    fun(n-1);
    fun(n-1);
    System.out.print("*");
           
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

       fun(3);
    }
}
//8. Product of digits using recursion
import java.util.*;

public class Main {
    static int product(int n) {
       if(n==0)
       return 1;
       return (n%10)*product(n/10);
  
           
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(product(n));
    }
}
//9. Power of two numbers
import java.util.*;
public class Main{
    public static int ptwo(int n,int m){
      
        if(m==0)
        return 1;
        return n*ptwo(n,m-1);
        
        
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
       System.out.println(ptwo(n,m)); 
    }
}

