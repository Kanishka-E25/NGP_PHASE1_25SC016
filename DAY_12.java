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
// 13. Stack Program
import java.util.*;

public class Main
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> s = new Stack<>();

        int n = sc.nextInt();

        // 1. Push elements into Stack
        for(int i = 0; i < n; i++) {
            s.push(sc.nextInt());
        }
        System.out.println("1. Push elements: " + s);

        // 2. Pop elements from Stack
        System.out.println("2. Pop element: " + s.pop());
        System.out.println("After Pop: " + s);

        // 3. Push elements
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("3. After Push: " + s);

        // 4. Peek - Get top element
        System.out.println("4. Peek: " + s.peek());

        // 5. Check whether Stack is empty
        System.out.println("5. Empty: " + s.empty());

        // 6. Search an element
        System.out.println("6. Search 20: " + s.search(20));

        // 7. Add element
        System.out.println("7. Add 10: " + s.add(10));
        System.out.println("After Add: " + s);

        // 8. Get element at particular index
        System.out.println("8. Get index 1: " + s.get(1));

        // 9. Set element at particular index
        System.out.println("9. Set index 1 to 100: " + s.set(1, 100));
        System.out.println("After Set: " + s);

        // 10. Check whether element is present
        System.out.println("10. Contains 30: " + s.contains(30));

        // 11. Size of Stack
        System.out.println("11. Size: " + s.size());

        // 12. Remove all elements
        s.clear();
        System.out.println("12. After Clear: " + s);

        // 13. Check empty
        System.out.println("13. Is Empty: " + s.empty());
    }
}
//14. Vector Inbuilt methods
import java.util.*;

public class Main
{
    public static void main(String[] args) {

        Vector<Integer> obj = new Vector<>();
        Scanner sc = new Scanner(System.in);

        int n, i;
        n = sc.nextInt();

        // 1. Add data
        for(i = 0; i < n; i++)
            obj.add(sc.nextInt());

        System.out.println("1. Add data: " + obj);

        // 2. Add element to first
        obj.addFirst(20);
        System.out.println("2. Add first: " + obj);

        // 3. Add element to last
        obj.addLast(10);
        System.out.println("3. Add last: " + obj);

        // 4. Get element at particular index
        System.out.println("4. Get element at index 2: " + obj.get(2));

        // 5. Get first element
        System.out.println("5. First element: " + obj.getFirst());

        // 6. Get last element
        System.out.println("6. Last element: " + obj.getLast());

        // 7. Change value at given index
        System.out.println("7. Set index 1 to 20: " + obj.set(1, 20));
        System.out.println("Updated Vector: " + obj);

        // 8. Remove element at particular index
        System.out.println("8. Remove index 2: " + obj.remove(2));

        // 9. Remove first element
        System.out.println("9. Remove first: " + obj.removeFirst());

        // 10. Remove last element
        System.out.println("10. Remove last: " + obj.removeLast());

        // 11. Check element present
        System.out.println("11. Contains 5: " + obj.contains(5));

        // 12. Total number of elements
        System.out.println("12. Size: " + obj.size());

        // 13. Capacity
        System.out.println("13. Capacity: " + obj.capacity());

        // 14. Check empty
        System.out.println("14. Is Empty: " + obj.isEmpty());

        // 15. First occurrence
        System.out.println("15. Index of 10: " + obj.indexOf(10));

        // 16. Last occurrence
        System.out.println("16. Last Index of 10: " + obj.lastIndexOf(10));

        // 17. Clear all elements
        obj.clear();
        System.out.println("17. After Clear: " + obj);

    }
}
