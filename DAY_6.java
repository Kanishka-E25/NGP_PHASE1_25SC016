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
