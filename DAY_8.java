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
