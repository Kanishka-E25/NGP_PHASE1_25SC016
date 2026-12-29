// LINKED LIST
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d)
    {
        this.data=d;
        this.next=null;
    }
}
class Main{
    Node head,tail;
    void insert(int d)
    {
        Node n=new Node(d);
        if(head==null)
        {
            head=n;
            tail=n;
        }
        else
        {
           tail.next=n;
           tail=n;
        }
    }
    void display()
    {
        if(head==null)
        {
            System.out.print("Linked list is empty");
            return;
        }
        else
        {
            Node tail=head;
            while(tail!=null)
            {
                System.out.print(tail.data+" ");
                tail=tail.next;
            }
        }
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        Main m=new Main();
        while(d!=-1)
        {
            m.insert(d);
            d=sc.nextInt();
        }
        m.display();
    }
}

//SUM OF NODES
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d)
    {
        this.data=d;
        this.next=null;
    }
}
class Main{
    Node head,tail;
    void insert(int d)
    {
        Node n=new Node(d);
        if(head==null)
        {
            head=n;
            tail=n;
        }
        else
        {
            tail.next=n;
            tail=n;
        }
    }
    void sum()
    {
        int sum=0;
        if(head==null)
        {
            System.out.print("linked list is empty");
            return;
        }
        else{
            Node tail=head;
            while(tail!=null)
            {
               sum+=tail.data;
               tail=tail.next;
            }
        }
        System.out.print("Sum: "+sum);
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        Main m=new Main();
        while(d!=-1)
        {
            m.insert(d);
            d=sc.nextInt();
        }
        m.sum();
    }
}

//odd and even counts
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d)
    {
        this.data=d;
        this.next=null;
    }
}
class Main{
    Node head,tail;
    void insert(int d)
    {
        Node n=new Node(d);
        if(head==null)
        {
            head=n;
            tail=n;
        }
        else
        {
            tail.next=n;
            tail=n;
        }
    }
    void sum()
    {
        int ec=0;
        int oc=0;
        if(head==null)
        {
            System.out.print("linked list is empty");
            return;
        }
        else{
            Node tail=head;
            while(tail!=null)
            {
               if((tail.data)%2==0)
               ec++;
               else
               oc++;
               tail=tail.next;
            }
        }
        System.out.println("even data count: "+ec);
        System.out.println("odd data count: "+oc);
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        Main m=new Main();
        while(d!=-1)
        {
           
            d=sc.nextInt();
            m.insert(d);
     
        }
        m.sum();
    }
}

//MAXIMUM ELEMNET IN A LINKEDLIST
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d)
    {
        this.data=d;
        this.next=null;
    }
}
class Main{
    Node head,tail;
    void insert(int d)
    {
        Node n=new Node(d);
        if(head==null)
        {
            head=n;
            tail=n;
        }
        else
        {
            tail.next=n;
            tail=n;
        }
    }
    void max()
    {
        int max=Integer.MIN_VALUE;
        if(head==null)
        {
            System.out.print("linked list is empty");
            return;
        }
        else{
            Node tail=head;
            while(tail!=null)
            {
               if((tail.data)>max)
               max=tail.data;
               tail=tail.next;
            }
        }
        System.out.println("Maximum element: "+max);
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        Main m=new Main();
        while(d!=-1)
        {
            m.insert(d);
            d=sc.nextInt();
        }
        m.max();
    }
}

//MINIMUM ELEMNT IN A LINKEDLIST
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d)
    {
        this.data=d;
        this.next=null;
    }
}
class Main{
    Node head,tail;
    void insert(int d)
    {
        Node n=new Node(d);
        if(head==null)
        {
            head=n;
            tail=n;
        }
        else
        {
            tail.next=n;
            tail=n;
        }
    }
    void min()
    {
        int minimum=Integer.MAX_VALUE;
        if(head==null)
        {
            System.out.print("linked list is empty");
            return;
        }
        else{
            Node tail=head;
            while(tail!=null)
            {
               if((tail.data)<minimum)
               minimum=tail.data;
               tail=tail.next;
            }
        }
        System.out.println("Minimum element: "+minimum);
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        Main m=new Main();
        while(d!=-1)
        {
            m.insert(d);
            d=sc.nextInt();

        }
        m.min();
    }
}

//SPECFIC ELEMENT IN A LINKED LIST
import java.util.*;

class Node {
    int data;
    Node next;

    Node(int d) {
        this.data = d;
        this.next = null;
    }
}

class Main {
    Node head, tail;

    void insert(int d) {
        Node n = new Node(d);

        if (head == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
    }

    void display(int m) {
        if (head == null) {
            System.out.println("Linked list is empty");
            return;
        }

        Node temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.data == m) {
                found = true;
                break;
            }
            temp = temp.next;
        }

        if (found)
            System.out.println("Element found");
        else
            System.out.println("Element not found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int d = sc.nextInt();
        Main m = new Main();

        while (d != -1) {
            m.insert(d);
            d = sc.nextInt();
        }

        m.display(v);
    }
}

//DOUBLY LINLEDLIST
import java.util.*;
class Node{
    int data;
    Node next;
    Node prev;
    Node(int d)
    {
        this.data=d;
        this.next=null;
        this.prev=null;
    }
}
class Main{
    Node head,tail;
    void insert(int d)
    {
        Node n=new Node(d);
        if(head==null)
        {
            head=n;
            tail=n;
        }
        else
        {
           tail.next=n;
           tail=n;
        }
    }
    void display()
    {
        if(head==null)
        {
            System.out.print("Linked list is empty");
            return;
        }
        else
        {
            Node tail=head;
            while(tail!=null)
            {
                System.out.print(tail.data+" ");
                tail=tail.next;
            }
        }
    }
    public static void main (String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        Main m=new Main();
        while(d!=-1)
        {
            m.insert(d);
            d=sc.nextInt();
        }
        m.display();
    }
}
