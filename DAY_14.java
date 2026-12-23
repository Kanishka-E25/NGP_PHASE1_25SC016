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
