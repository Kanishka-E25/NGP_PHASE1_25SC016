// 1 MISSING NUMBER
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n-1];
        int sum=0;
        for(int i=0;i<n-1;i++)
        {
        arr[i]=sc.nextInt();
        sum+=arr[i];
        }
        int ans=n*(n+1)/2;
        System.out.print("missing number:"+(ans-sum));
       
    }
}

// 2D ARRAY PROGRAM
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int arr[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            arr[i][j]=sc.nextInt();
        }
        for(int i=0;i<r;i++,System.out.println())
        {
            for(int j=0;j<c;j++)
            System.out.print(arr[i][j]+" ");
        }
       
    }
}

// 3 DIAGONAL ELEMENT PROGRAM
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            arr[i][j]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
           
        System.out.print(arr[i][i]+" ");
        System.out.println();
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i][n-1-i]+" ");
        }
       
    }
}

// 4 Transpose  of an 2d array
import java.util.*;
class Main{
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int arr[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            arr[i][j]=sc.nextInt();
        }
        for(int i=0;i<c;i++,System.out.println())
        {
            for(int j=0;j<r;j++)
            System.out.print(arr[j][i]+" ");
        }
       
    }
}
//5.Left rotation of an array
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int i,k,j;
        int temp=0;
        for(i=0;i<n;i++)
        arr[i]=sc.nextInt();
        k=sc.nextInt();
        for( j=1;j<=k;j++)
        {
         temp=arr[0];
         for(i=0;i<n-1;i++)
         {
             arr[i]=arr[i+1];
         }
         arr[n-1]=temp;
        }
        for(int c:arr)
       System.out.print(c+" ");
    }
}
//6.Right rotation of an array
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int i,k,j;
        int temp=0;
        for(i=0;i<n;i++)
        arr[i]=sc.nextInt();
        k=sc.nextInt();
        for( j=1;j<=k;j++)
        {
         temp=arr[n-1];
         for(i=n-1;i>0;i--)
         {
             arr[i]=arr[i-1];
         }
         arr[0]=temp;
        }
        for(int c:arr)
       System.out.print(c+" ");
    }
}
