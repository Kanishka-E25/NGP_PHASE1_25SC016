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
