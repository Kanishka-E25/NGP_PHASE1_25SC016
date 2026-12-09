//1. Time valid or not
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int h=sc.nextInt();
        int m=sc.nextInt();
        int s=sc.nextInt();
        if((h>=0&&h<=23)&&(m>=0&&m<=59)&&(s>=0&&s<=59))
            System.out.println("Valid");
        else
        System.out.println("Invalid");
        
    }
}
//2.Switch case
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                    System.out.println("CSE");
                    break;    
            case 2:
                    System.out.println("EEE");
                    break;
            case 3:
                    System.out.println("CSBS");
                   break;  
            case 4:
                    System.out.println("CS");
                    break;
            case 5:
                    System.out.println("AIML");
                    break;
            default:
                    System.out.println("INVALID");
        }
    }
}
//3.add and sub using switch case
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        char ch=sc.next().charAt(0);
        switch(ch){
            case '+':
                
                    System.out.println(a+b);
                    break;
                
            case '-':
                
                    System.out.println(a-b);
                    break;
                
       
            default:
                    System.out.println("INVALID");
        }
    }
}
//4.for loop for printing range of numbers
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int i=sc.nextInt();
        int n=sc.nextInt();
        for(;i<n;i++){
            System.out.println(i);
        }
       
    }
}
//5.Program to print divisors of the number within the number
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        for(int i=1;i<=a;i++){
            if(a%i==0)
            System.out.println(i);
        }
    }
}
}
//6.Factorial of given number using for loop
import java.util.*;
class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int fact=1;
		for(int i=1; i<=a; i++) {
			fact*=i;
		}
		System.out.println(fact);

	}
}
//7. Multiplication Table
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        for(int i=1;i<=b;i++){
            System.out.println(a+"*"+i+"="+i*a);
        }
    }
}
//8.Multiplication without "*" operator
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int m=0;
        for(int i=1;i<=b;i++){
            m=m+a;
            
            System.out.println(a+"*"+i+"="+m);
            
        }
    }
}
//9.Count the number of digits
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int count=0;
        while(a!=0){
            a=a/10;
            count++;
            
        }
        System.out.println(count);
    }
}
//10.Sum of digits
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int sum=0;
        while(a!=0){
            int n=a%10;
            sum+=n;
            a=a/10;
            
        }
        System.out.println(sum);
    }
}
