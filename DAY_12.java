//1. Simple program for ArrayList
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList obj=new ArrayList();
		obj.add(10);
	    obj.add(20);
	    obj.add(30);
	    obj.add("Hiiii");
	    System.out.println(obj);
	    
	}
}
//2. Getting input for ArrayList
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int i,n;
		n=sc.nextInt();
		for(i=0;i<n;i++)
		obj.add(sc.nextInt());
	
	    System.out.println(obj);
	    
	}
}
//3.Bounded type
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		obj.add(10);
		obj.add(20);
		obj.add(2.5);
	
	    System.out.println(obj);
	    
	}
}
o/p
error: incompatible types: double cannot be converted to Integer
obj.add(2.5);
//4.Inserting a value at given index
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
		obj.add(1,2);
		System.out.println(obj);
		
	    
	}
}
//5.Printing a value at a particular index
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
		System.out.println(obj.get(3));
		
	    
	}
}
//6.Replacing a alus at the given position
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
		obj.set(2,4);
		System.out.println(obj);
		System.out.println(obj.get(2));
		
	    
	}
}

//7. Removing the value using index value
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
		obj.remove(4);
		System.out.println(obj);
		System.out.println(obj.get(2));
		
	    
	}
}
//8.Removing a particular value in the arraylist
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
		obj.remove(Integer.valueOf(10));
		System.out.println(obj);
		System.out.println(obj.size());
		
	    
	}
}
//9.To check whether the array is empty or not
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
		obj.remove(Integer.valueOf(10));
		System.out.println(obj);
		System.out.println(obj.isEmpty());
		
	    
	}
}
//10. To print the first and last occuring value of a given number
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> obj=new ArrayList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		obj.add(sc.nextInt());
		System.out.println(obj);
	        
		System.out.println(obj.indexOf(10));
		System.out.println(obj.lastIndexOf(10));
		
	    
	}
}
//11. Methods in linked list
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		LinkedList obj=new LinkedList();
		Scanner sc=new Scanner(System.in);
		int n,i;
		n=sc.nextInt();
		for( i=0;i<n;i++)
		//1.Used to add data to the linked list
		obj.add(sc.nextInt());
		System.out.println(obj);
		//2.Used to add element to the first
		obj.addFirst(20);
		System.out.println(obj);
		//3.Used to add element to the last
		obj.addLast(10);
	    System.out.println(obj);
	    //4.Used to print an element at particular index
	    System.out.println(obj.get(2));
	    //5.Used to print the element at the first index 
	    System.out.println(obj.getFirst());
	    //6.Used to print the element at the last index 
	    System.out.println(obj.getLast());
	    //7.Used to change the value at the given index
	    System.out.println(obj.set(1,20));
	    //8. Remove an element at a particular index 
	    System.out.println(obj.remove(2));
	    //9. Remove first element
	    System.out.println(obj.removeFirst());
	    //10. Remove last element
	    System.out.println(obj.removeLast());
	    //11.to check whether an element is Present 
	    System.out.println(obj.contains(5));
	    //12.return total number of elements
	    System.out.println(obj.size());
	    //13.removes all elements
	   obj.clear();
	    //14.to check if the list is empty
	    System.out.println(obj.isEmpty());
	
		System.out.println(obj.indexOf(10));
		System.out.println(obj.lastIndexOf(10));
		
	    
	}
}
//12. Program to print total and average of student marks
import java.util.*;
public class Main
{
    public static void main(String[] args){
        ArrayList<Integer> a=new ArrayList();
        Scanner sc=new Scanner(System.in);
        int tot=0;
       
        System.out.println("Enter five subject mark");
        for(int i=0;i<5;i++){
            a.add(sc.nextInt());
        }
        for(int i:a){
            tot+=i;        }
        double avg=(double)tot/a.size();
        System.out.println("Total Marks: "+tot+"\nAverage: "+avg);
    }
}
//13 Stack program
import java.util.*;
public class Main
{
 
    
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	   Stack<Integer> s=new Stack();
	   int n=sc.nextInt();
	   for(int i=0;i<n;i++){
	       s.push(sc.nextInt());
	   }
	   for(int i=0;i<n;i++){
	      System.out.println(s.pop());
	   }
	   s.push(10);
	   s.push(20);
	   s.push(30);
	   System.out.println(s.peek());
	   System.out.println(s.empty());
	   System.out.println(s.search(20));
	   
	   System.out.println(s.add(10));
	   System.out.println(s.get(1));
	   System.out.println(s.set(1,100));
	   System.out.println(s.contains(30));
	   
	}
}
