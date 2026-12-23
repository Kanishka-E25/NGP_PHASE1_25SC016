1.HashSet

import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    HashSet obj = new HashSet();
	    obj.add(10);
	    obj.add(20);
	    obj.add(15);
	    obj.add(80);
	    
		System.out.println(obj);
	}
}


2.TreeSet:

import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    TreeSet obj = new TreeSet();
	    obj.add(10);
	    obj.add(20);
	    obj.add(15);
	    obj.add(80);
	    
		System.out.println(obj);
	}
}

3.LinkedHashSet:

import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    LinkedHashSet obj = new LinkedHashSet();
	    obj.add(10);
	    obj.add(20);
	    obj.add(15);
	    obj.add(80);
	    
		System.out.println(obj);
	}
}

4.

import java.util.*;
class Main{
    public static void main (String[] args) {
        // 1. add()
        System.out.println("Adds an element to the HashSet. Duplicate elements are not allowed.");
        HashSet<Integer> hs = new HashSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        System.out.println(hs);
        
        // 2. remove()
        System.out.println("Removes the specified element from the HashSet.");
        hs.remove(10);
        
        System.out.println(hs);
        // 3. contains()
        System.out.println("Checks whether the specified element is present in the HashSet. Returns true or false.");
        System.out.println(hs.contains(20));
        
        //4. size()
        System.out.println("Returns the total number of elements present in the HashSet.");
        System.out.println(hs.size());
        
        //5. isEmpty()
        System.out.println("Checks whether the HashSet is empty. Returns true if empty, otherwise false.");
        System.out.println(hs.isEmpty());
        
        //6. clear()
        System.out.println("Remove all elements from the set");
        hs.clear();
        System.out.println(hs);
        
        //7. addAll()
        System.out.println("Adds all elements from another collection into the HashSet. Duplicate elements are ignored.");
        HashSet<Integer> hs1 = new HashSet();
        hs1.add(10);
        hs1.add(20);
        hs1.add(30);
        
        hs.add(20);
        hs.add(30);
        
        hs.addAll(hs1);
        System.out.println(hs);
        
        //8. removeAll() 
        System.out.println("Removes all elements that are common between two collections from the HashSet.");
        hs.add(10);
        hs.add(20);
        hs.add(30);
        
        HashSet<Integer> hs2 = new HashSet<>();
        hs2.add(20);
        hs2.add(30);
        
        hs.removeAll(hs2);
        System.out.println(hs);
        
        //9. retainAll()
        System.out.println("Keeps only the common elements between two collections and removes the remaining elements.");
        hs.retainAll(hs2);
        System.out.println(hs);
        //10. iterator()
        System.out.println("Returns an iterator to traverse the elements present in the HashSet.");
        hs.add(10);
        hs.add(20);
        hs.add(30);
        
        Iterator<Integer> it = hs.iterator();
        
        while (it.hasNext()){
            System.out.println(it.next());
        }
        
    }
}


2.LINKED HASH SET
/*1. Common Inbuilt Methods in LinkedHashSet
1. add()
Adds an element to the LinkedHashSet. Duplicate elements are not allowed.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

2. remove()
Removes the specified element from the LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);
lhs.remove(10);

3. contains()
Checks whether the specified element is present in the LinkedHashSet. Returns true or false.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.contains(20);

4. size()
Returns the total number of elements present in the LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);
lhs.size();

5. isEmpty()
Checks whether the LinkedHashSet is empty. Returns true if empty; otherwise, false.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.isEmpty();

6. clear()
Removes all elements from the LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);
lhs.clear();

7. addAll()
Adds all elements from another collection into the LinkedHashSet. Duplicate elements are ignored.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);

LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
lhs2.add(20);
lhs2.add(30);

lhs.addAll(lhs2);

8. removeAll()
Removes all elements from the first LinkedHashSet that are present in the second LinkedHashSet.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
lhs2.add(20);
lhs2.add(30);

lhs.removeAll(lhs2);

9. retainAll()
Keeps only the common elements between two LinkedHashSets and removes the remaining elements.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

LinkedHashSet<Integer> lhs2 = new LinkedHashSet<>();
lhs2.add(20);
lhs2.add(30);

lhs.retainAll(lhs2);

10. iterator()
Returns an Iterator object to traverse the elements in the LinkedHashSet one by one.
LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
lhs.add(10);
lhs.add(20);
lhs.add(30);

Iterator<Integer> it = lhs.iterator();*/
import java.util.*;
public class Main
{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Set <Integer> s = new LinkedHashSet<>();
Set <Integer> hs = new LinkedHashSet<>();
int n= sc.nextInt();
System.out.println("Enter set 1 elements:");
for(int i=0;i<n;i++)
s.add(sc.nextInt());
int m=sc.nextInt();
System.out.println("Enter set 2 elements:");
for(int i=0;i<m;i++)
hs.add(sc.nextInt());
System.out.println("Given set 1:"+s);
System.out.println("Given set 2:"+hs);
s.remove(10);
System.out.println("Removing:"+s);
System.out.println("Contains:"+s.contains(50));
System.out.println("Size:"+s.size());
hs.addAll(s);
System.out.println("Add all:"+hs);
hs.removeAll(s);
System.out.println("Remove all:"+hs);
hs.add(20);
hs.add(30);
hs.retainAll(s);
System.out.println("Retain all:"+hs);
hs.clear();
System.out.println("Clear:"+hs);
System.out.println("Is empty:"+hs.isEmpty());
Iterator<Integer> i = s.iterator();
System.out.println("Printing using iterator: ");
while(i.hasNext()){
   int x=i.next();
   System.out.print(x+" ");
}
}
}

/*1. add()
Adds an element to the TreeSet. Duplicate elements are not allowed. Elements are stored in ascending order by default.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(30);
ts.add(10);
ts.add(20);

2. remove()
Removes the specified element from the TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.remove(10);

3. contains()
Checks whether the specified element is present in the TreeSet. Returns true or false.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.contains(20);

4. size()
Returns the total number of elements present in the TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.size();

5. isEmpty()
Checks whether the TreeSet is empty. Returns true if empty; otherwise, false.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.isEmpty();

6. clear()
Removes all elements from the TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.clear();

7. addAll()
Adds all elements from another collection into the TreeSet. Duplicate elements are ignored.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);

TreeSet<Integer> ts2 = new TreeSet<>();
ts2.add(20);
ts2.add(30);

ts.addAll(ts2);

8. removeAll()
Removes all elements from the first TreeSet that are present in the second TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);

TreeSet<Integer> ts2 = new TreeSet<>();
ts2.add(20);
ts2.add(30);

ts.removeAll(ts2);

9. retainAll()
Keeps only the common elements between two TreeSets and removes the remaining elements.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);

TreeSet<Integer> ts2 = new TreeSet<>();
ts2.add(20);
ts2.add(30);

ts.retainAll(ts2);

10. iterator()
Returns an Iterator object to traverse the elements in the TreeSet one by one in ascending order.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(30);
ts.add(10);
ts.add(20);

Iterator<Integer> it = ts.iterator();
11. first()
Returns the first (smallest) element in the TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(30);
ts.add(10);
ts.add(20);
ts.first();
12. last()
Returns the last (largest) element in the TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(30);
ts.add(10);
ts.add(20);
ts.last();
13. higher()
Returns the smallest element strictly greater than the specified element.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.higher(20);
14. lower()
Returns the largest element strictly smaller than the specified element.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.lower(20);
15. ceiling()
Returns the smallest element greater than or equal to the specified element.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.ceiling(15);
16. floor()
Returns the largest element smaller than or equal to the specified element.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.floor(25);
17. pollFirst()
Removes and returns the first (smallest) element. Returns null if the TreeSet is empty.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.pollFirst();
18. pollLast()
Removes and returns the last (largest) element. Returns null if the TreeSet is empty.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.pollLast();
19. descendingSet()
Returns a reverse-order view of the TreeSet.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.descendingSet();
20. subSet()
Returns a view of elements within the specified range. The starting value is included and the ending value is excluded by default.
TreeSet<Integer> ts = new TreeSet<>();
ts.add(10);
ts.add(20);
ts.add(30);
ts.add(40);
ts.subSet(10, 30);*/
import java.util.*;
public class Main
{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
TreeSet <Integer> s = new TreeSet<>();
TreeSet <Integer> hs = new TreeSet<>();
int n= sc.nextInt();
System.out.println("Enter set 1 elements:");
for(int i=0;i<n;i++)
s.add(sc.nextInt());
int m=sc.nextInt();
System.out.println("Enter set 2 elements:");
for(int i=0;i<m;i++)
hs.add(sc.nextInt());
System.out.println("Given set 1:"+s);
System.out.println("Given set 2:"+hs);
s.remove(10);
System.out.println("Removing:"+s);
System.out.println("Contains:"+s.contains(50));
System.out.println("Size:"+s.size());
hs.addAll(s);
System.out.println("Add all:"+hs);
hs.removeAll(s);
System.out.println("Remove all:"+hs);
hs.add(20);
hs.add(30);
hs.retainAll(s);
System.out.println("Retain all:"+hs);
hs.clear();
System.out.println("Clear:"+hs);
System.out.println("Is empty:"+hs.isEmpty());
Iterator<Integer> i = s.iterator();
System.out.println("Printing using iterator: ");
while(i.hasNext()){
   int x=i.next();
   System.out.print(x+" ");
}
System.out.println();
System.out.println("First element:"+s.first());
System.out.println("Last element:"+s.last());
System.out.println("Higher element:"+s.higher(30));
System.out.println("Lower element:"+s.lower(30));
System.out.println("Ceiling element:"+s.ceiling(5));
System.out.println("Floor element:"+s.floor(45));
System.out.println("Sub set:"+s.subSet(20,40));
System.out.println("Reverse order tree set:"+s.descendingSet());
System.out.println("Removing First element:"+s.pollFirst());
System.out.println("Removing last element:"+s.pollLast());
}
}
//Deque

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();

        // Adding elements
        dq.add(10);
        dq.add(20);
        dq.add(30);
        System.out.println("Deque: " + dq);

        // Add at first
        dq.addFirst(5);
        System.out.println("Add First: " + dq);

        // Add at last
        dq.addLast(40);
        System.out.println("Add Last: " + dq);

        // Offer methods
        dq.offer(50);
        dq.offerFirst(1);
        dq.offerLast(60);
        System.out.println("After Offer: " + dq);

        // Get first and last
        System.out.println("Get First: " + dq.getFirst());
        System.out.println("Get Last: " + dq.getLast());

        // Peek methods
        System.out.println("Peek: " + dq.peek());
        System.out.println("Peek First: " + dq.peekFirst());
        System.out.println("Peek Last: " + dq.peekLast());

        // Remove methods
        dq.remove();
        System.out.println("Remove: " + dq);

        dq.removeFirst();
        System.out.println("Remove First: " + dq);

        dq.removeLast();
        System.out.println("Remove Last: " + dq);

        // Poll methods
        dq.poll();
        System.out.println("Poll: " + dq);

        dq.pollFirst();
        System.out.println("Poll First: " + dq);

        dq.pollLast();
        System.out.println("Poll Last: " + dq);

        // Other methods
        System.out.println("Contains 20: " + dq.contains(20));
        System.out.println("Size: " + dq.size());
        System.out.println("Is Empty: " + dq.isEmpty());

        // Remove specific element
        dq.remove(20);
        System.out.println("After Remove 20: " + dq);

        // Iterate
        System.out.println("Elements:");
        for (int x : dq) {
            System.out.println(x);
        }

        // Clear
        dq.clear();
        System.out.println("After Clear: " + dq);
    }
}
