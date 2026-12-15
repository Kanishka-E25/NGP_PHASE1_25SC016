//1. Binary search
import java.util.*;
public class Main{
    public static void main(String args[]){
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
     int arr[]=new int[n];
     for(int i=0;i<n;i++){
         arr[i]=sc.nextInt();
    int low=0;
    int high=n-1;
    int flag=0;
    int t=sc.nextInt();
    while(low<=high){
        int mid=(low+high)/2;
        if(arr[mid]==t)
        {
            flag=1;
            System.out.println("FOUND");
            break;
        }
        else if(arr[mid]<t)
        {low=mid+1;
        }
        else
        high=mid-1;
        
        
    }
     }
    }
    
}
//2.Bubble sort
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int temp=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        for(int i=0;i<n-1;i++)
        for(int j=0;j<n-1-i;j++){
            if(arr[j]>arr[j+1])
            temp=arr[j];
            arr[j]=arr[j+1];
            arr[j+1]=temp;
            
        }
        for(int i=0;i<n;i++)
        System.out.print(arr[i]+" ");
    }
}
//3.Selection sort
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        for(int i=0;i<n-1;i++){
           int min=i; 
        for(int j=i+1;j<n;j++){
            if(arr[min]>arr[j])
            min=j;
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
        for(int i=0;i<n;i++)
        System.out.print(arr[i]+" ");
    }
}
//4.Insertion sort
import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        for(int i=1;i<n;i++){
           int key=arr[i];
           int j=i-1;
           while(j>=0&&arr[j]>key){
               arr[j+1]=arr[j];
               j--;
           }
           arr[j+1]=key;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

