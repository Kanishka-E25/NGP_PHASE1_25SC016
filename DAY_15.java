//1. Sum of elements in an array using recursion
import java.util.*;
public class Main
{ static int sum(int arr[],int n){
    if(n==0)
    return 0;
    return arr[n-1]+sum(arr,n-1);
}
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++){
	        arr[i]=sc.nextInt();
	    }
		System.out.println(sum(arr,n));
	}
}
//2. Find the maximum of array 
import java.util.*;
public class Main
{ static int max(int arr[],int n){
    if(n==1)
    return arr[0];
    int res=max(arr,n-1);
    if(arr[n-1]>res)
    return arr[n-1];
    return res;
    
}
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++){
	        arr[i]=sc.nextInt();
	    }
		System.out.println(max(arr,n));
	}
}
//3. Reversing the elements of array
import java.util.*;
public class Main
{ static void rev(int start,int arr[],int end){
    if(start>=end)
    return;
    int temp=arr[start];
    arr[start]=arr[end];
    arr[end]=temp;
     rev(start+1,arr,end-1);
}
public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    int arr[]=new int[n];
	    for(int i=0;i<n;i++){
	        arr[i]=sc.nextInt();
	    }
		rev(0,arr,n-1);
		for(int i=0;i<n;i++)
		System.out.print(arr[i]+" ");	}
}
//consecutive program for  1
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0, max = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num == 0) {
                count++;
                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }
        System.out.println(max);
    }
}
//Reversing the number
import java.util.*;
class Main{
    static int  mcz(int arr[],int n, int m,int fm){
        if(n==arr.length)
        return fm;
        if(arr[n]==0){
        m++;
        if(m>fm)
        fm=m;
        }
        else
        m=0;
        return mcz(arr,n+1,m,fm);
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int arr [] = new int [n];
        for(int i=0;i<n;i++)
        arr[i] = sc.nextInt();
        int res =mcz(arr,0,0,0);
        System.out.print(res+" ");
    }
}
