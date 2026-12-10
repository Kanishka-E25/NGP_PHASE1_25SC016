// 1 COUNT THE PRIME DIGITS IN A GIVEN NUMBER
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int count=0;
        while(n!=0){
            int d=n%10;
            if(d==2||d==3||d==5||d==7)
            count++;
            n=n/10;
        }
        System.out.print(count);
    }
}

// 2 PRIME NUMBER
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int count=0;
        if(n<=1)
          return;
        for(int i=2;i<=n/2;i++)
        {
            if(n%i==0)
            {
                count++;
                System.out.print("NOT A PRIME NUMBER");
                break;
            }
        }
            if(count==0)
              System.out.print("PRIME NUMBER");
       
    }
}

// 3 STARTING AND ENDING RANGE OF PRIME NUMBERS(TCS QUESTION)
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner obj=new Scanner(System.in);
        int n1=obj.nextInt();
        int n2=obj.nextInt();
        for(int j=n1;j<=n2;j++)
        {
           int c=0;
           for(int i=2;i<=j/2;i++)
           {
               if(j%i==0)
               {
                   c++;
                   break;
               }
           }
           if(c==0)
           System.out.print(j+" ");
        }
    }
}

// 4 PRIME NUMBERS(WHILE LOOP)
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner obj=new Scanner(System.in);
        int n1=obj.nextInt();//0
        int n2=obj.nextInt();
        while(n1<=1)
        n1=n1+1;
        for(int j=n1;j<=n2;j++)
        {
           int c=0;
           for(int i=2;i<=j/2;i++)
           {
               if(j%i==0)
               {
                   c++;
                   break;
               }
           }
           if(c==0)
           System.out.print(j+" ");
        }
    }
}

// 5 ARMSTRONG NUMBER
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n,c=0,sum=0,d;
        while(n!=0)
        {
            n=n/10;
            c++;
        }
        n=temp;
        while(n!=0)
        {
            d=n%10;
            sum=sum+(int)Math.pow(d,c);
            n=n/10;
        }
        if(sum==temp)
        System.out.print("Armstrong Number");
        else
        System.out.print("Not a Armstrong Number");
    }
}

// 6 PATTERN COMBINATION OF BASE 3&1
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);                          
        int n=sc.nextInt();                                            
        int row,col;
        for(row=0;row<n;row++,System.out.println())
        {
            for(col=0;col<n-row-1;col++)
                System.out.print(" ");
            for(col=0;col<n;col++)
                System.out.print("*");
        }
    }
}

// 7 PATTERN COMBINATION OF BASE 2&1
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for(row=0;row<n;row++,System.out.println())
        {
            for(col=0;col<=row-1;col++)
                System.out.print(" ");
            for(col=0;col<n;col++)
                System.out.print("*");
        }
    }
}

// 8 PATTERN COMBINATION OF BASE 3,2,3
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for(row=0;row<n;row++,System.out.println())
        {
            for(col=0;col<n-row;col++)
                System.out.print("*");
            for(col=0;col<=row-1;col++)
                System.out.print(" ");
            for(col=0;col<n-row;col++)
                System.out.print("*");
        }
    }
}

// 9 PATTERN COMBINATION OF BASE 2,3,2
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for(row=0;row<n;row++,System.out.println()){
            for(col=0;col<=row;col++)
                System.out.print("*");
            for(col=0;col<n-row-1;col++)
                System.out.print(" ");
            for(col=0;col<=row;col++)
                System.out.print("*");
        }
    }
}

// 10 UP AND DOWN PATTERN
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for(row=0;row<n-1;row++,System.out.println())
        {
            for(col=0;col<=row;col++)
                System.out.print("*");
        }
        for(row=0;row<n;row++,System.out.println())
        {
            for(col=0;col<n-row;col++)
                System.out.print("*");
           
        }
    }
}

// 11 PATTERNS BASE 2,3,3,2
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int row,col;
        for(row=0;row<n;row++,System.out.println())
        {
            for(col=0;col<=row;col++)
               System.out.print("*");
            for(col=0;col<n-row-1;col++)
               System.out.print(" ");
            for(col=0;col<n-row-1;col++)
               System.out.print(" ");
            for(col=0;col<=row;col++)
               System.out.print("*");
        }
    }
}

// 12 BUTTERFLY PATTERN
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int row,col;
        for(row=0;row<n-1;row++,System.out.println())
        {
            for(col=0;col<=row;col++)
               System.out.print("*");
            for(col=0;col<n-row-1;col++)
               System.out.print(" ");
            for(col=0;col<n-row-1;col++)
               System.out.print(" ");
            for(col=0;col<=row;col++)
               System.out.print("*");
        }
        for(row=0;row<n;row++,System.out.println())
        {
            for(col=0;col<n-row;col++)
               System.out.print("*");
            for(col=0;col<=row-1;col++)
               System.out.print(" ");
            for(col=0;col<=row-1;col++)
               System.out.print(" ");
            for(col=0;col<n-row;col++)
               System.out.print("*");
        }
    }
}
//13 Hollow diamond pattern
import java.util.*;
class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int i,j;
		for( i=0;i<n;i++,System.out.println())
		{
		    for( j=0;j<n-i;j++)
		    System.out.print("*");
		    for (j=0;j<i;j++ )
		    System.out.print(" ");
		    for (j=0;j<i;j++ )
		    System.out.print(" ");
		    for(j=0;j<n-i;j++)
		    System.out.print("*");
		}
		for( i=0;i<n;i++,System.out.println())
		{
		    for( j=0;j<=i;j++)
		    System.out.print("*");
		    for (j=0;j<n-i-1;j++ )
		    System.out.print(" ");
		    for (j=0;j<n-i-1;j++ )
		    System.out.print(" ");
		    for(j=0;j<=i;j++)
		    System.out.print("*");
		}


		}



	}
Number patterns
//1 repeating the row value
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<n;col++)
          System.out.print(row+1);
          
      }
}
}
//2 Numbers in increasing pattern
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          System.out.print(row+1);
          
      }
}
}
//3 Numbers in Decreasing pattern
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<n-row;col++)
          System.out.print(col+1);
          
      }
}
}
//4 Numbers in different row
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      int a=1;
      
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          {
          System.out.print(a+" ");
          a++;
          }
      }
      
}
}
//5 Numbers in increasing order
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          {
          System.out.print(col+1);
         
          }
      }
      
}
}
//6 half diamond
import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row;
      for(row=0;row<n-1;row++,System.out.println())
      {
          for(col=0;col<=row;col++)
          
          System.out.print(row+1);
         
          
      } for(row=0;row<n;row++,System.out.println())
      {
          for(col=0;col<n-row;col++)
          
          System.out.print(n-row);
         
          
      }
      
      
}
}
//7 odd even corresponding rows

import java.util.*;
class Main 
{
    public static void main (String[] args) {
      Scanner obj=new Scanner(System.in);
      int n=obj.nextInt();
      int col,row,a;
      for(row=0;row<n;row++,System.out.println())
      {
          if(row%2==0){
              a=1;
          }
          else
          a=2;
          
          for(col=0;col<=row;col++){
              System.out.print(a+" ");
              a+=2;
             
                 
                 
          }
