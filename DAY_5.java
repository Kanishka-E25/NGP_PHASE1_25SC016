//1.Hollow square pattern
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i,j;
        for( i=0;i<n;i++,System.out.println()){
            for( j=0;j<n;j++){
                if(i==0||i==n-1||j==0||j==n-1)
                System.out.print("*");
                else
                System.out.print(" ");
        }
    }
}
}
//2.diagonal stars
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for( row=0;row<n;row++,System.out.println()){
            for( col=0;col<n;col++){
                if(row==col||col==n-1-row)
                System.out.print("*");
                else
                System.out.print(" ");
        }
    }
}
}
//3. Alternate 0s and 1s
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for( row=0;row<n;row++,System.out.println()){
            for( col=0;col<n;col++){
                if((row+col)%2==0)
                System.out.print("0");
                else
                System.out.print("1");
        }
    }
}
}
//NOTES
1.Data Structures 
• When memory is allocated continuously, the memory blocks are 
organized in a systematic manner. 
• Data from the program is stored in the main memory (RAM). To store 
and access this data efficiently, it must be arranged in an organized way.  
• The method of organizing and managing data in memory is called a Data 
Structure. 
2.Definition: 
A Data Structure is a way of organizing, storing, and managing data in memory 
so that it can be accessed and modified efficiently. 
3.Array 
The most basic and widely used data structure is the Array. 
4.What is an Array? 
An array is a collection of elements of the same data type stored in 
contiguous memory locations.
5.Scalar Variable 
A scalar variable can store only one value. 
int n; 
float f; 
double x; 
char ch; 
Variable Stores 
n 
f 
x 
One integer 
One float 
One double 
Variable Stores 
ch 
Array 
int a[]=new int[5]; 
One character 
Stores 5 integer values using a single variable name.
6.Advantages of Array 
1. Stores multiple values using one variable name.  
2. Memory is allocated continuously.  
3. Easy access using index values.  
4. Reduces the number of variables.  
7.Syntax: 
datatype arrayname[]=new datatype[];


//1. Getting the array values as input and printing it
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        arr[i]=sc.nextInt();
        for(int i=0;i<n;i++)
        System.out.print(arr[i]+" ");
        }
    }
//2.Printing the sum of array elements
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int sum=0;
        for(int i=0;i<n;i++)
        arr[i]=sc.nextInt();
        sum+=arr[i];
        System.out.println("Sum of Elements:"+sum);
        
        }
    }
//3.Number of odd and even elements in an array
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int sum=0,odd=0,even=0;
        for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
        if(arr[i]%2==0)
        even++;
        else
        odd++;
        
        }
        System.out.println("Odd:"+odd);
        System.out.println("Even:"+even);
        
    }
}
//4.Swapping of two numbers using xor operator
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("After swapping:"+"a="+a+",b="+b);
    }
}
//5.Reversing the array elements
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        for(int j=n-1;j>=0;j--)
        System.out.print(arr[j]+" ");     
       
    }
}
//6.Average of even numbers that is divisible by 3
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        float sum=0;
        int count=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]%2==0&&arr[i]%3==0){
            sum+=arr[i];
            count++;}
        }
            float avg=sum/count;
            System.out.printf("Average:%.2f",avg);
        
       
    }
}
//7.Storing the reverse of the array in the same array
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int s=0;
        int e=n-1;
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        while(s<e){
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
            s++;
            e--;
            
        }
        for(int i=0;i<n;i++)
        System.out.print(arr[i]+" "); 
        
       
    }
}
//8. Searching of elements in an array
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int flag=0;
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        int key=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            if(arr[i]==key){
                flag=1;
                break;
            }
            
            
        }
        if(flag==1)
            System.out.println("Found");
        else
        System.out.println("Not Found");
        
        
       
    }
}
//9.Swapping adjacent values in array
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int temp=0;
        for(int i=0;i<n;i++)
        arr[i]=sc.nextInt();
        for(int i=0;i<n-1;i++){
            if(i%2==0){
            temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;}
            
        }
        for(int i=0;i<n;i++)
        System.out.print(arr[i]+" ");
        
    
    }
}
//10.Program for printing 0 and 1
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 int n=sc.nextInt();
	 int arr[]=new int[n];
	 int count=0;
	 for(int i=0;i<n;i++){
	  arr[i]=sc.nextInt();
	 if(arr[i]==0)
	 count++;}
	 
	 for(int i=0;i<count;i++){
	     System.out.print("0 ");
	 }
	 int m=n-count;
	 for(int i=0;i<m;i++){
	     System.out.print("1 ");
	 }
	 
	}
}
