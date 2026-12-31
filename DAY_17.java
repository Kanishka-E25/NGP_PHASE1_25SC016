1. CIRCULAR DOUBLY LINKED LIST
import java.util.*;
class Node
{
int data;
Node next,prev;
Node(int d)
{
this.data=d;           //10 ->add=1000
this.next=null;
this.prev = null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);       //20 -> add=2000
if(head==null)
{
head = n;
tail = n;
tail.next=head;
}
else
{
tail.next=n;         //1000.nextpart=2000
n.prev=tail;         //newnode.prev = 1000(tail)
n.next=head;         //newnode.next = 1000(head)
head.prev=n;         //(head)1000.prev = 2000(n)
tail=n;              // tail(1000) -> moves to the last inserted node.
}
}
void display()
{
if(head==null)
{
System.out.println("Circular Doubly linked list is empty");
return;
}
else
{
Node tail=head;
do {
System.out.print(tail.data+" ");
tail=tail.next;
} while(tail!=head);
}
}
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
obj.display();
}
}


2. SINGLY LINKED LIST INSERT AT FIRST
import java.util.*;
class Node
{
int data;
Node next;
Node(int d)
{
this.data=d;
this.next=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
}
else
{
tail.next=n;
tail=n;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head=n;
tail=n;
return;
}
}
void display()
{
if(head==null)
{
System.out.println("Singly linked list is empty");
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
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


3. SINGLY LINKED LIST INSERT AT POSITION
import java.util.*;
class Node
{
int data;
Node next;
Node(int d)
{
this.data=d;
this.next=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
}
else
{
tail.next=n;
tail=n;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head=n;
tail=n;
return;
}
Node tail=head;
for(int i=1; i<p-1; i++) {
tail=tail.next;
}
if(tail==null)
{
System.out.print("Invalid position");
return;
}
n.next=tail.next;
tail.next=n;
if(n.next==null)
tail=n;
}
void display()
{
if(head==null)
{
System.out.println("Singly linked list is empty");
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
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


4. SINGLY LINKED LIST INSERT AT END
import java.util.*;
class Node
{
int data;
Node next;
Node(int d)
{
this.data=d;
this.next=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
}
else
{
tail.next=n;
tail=n;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head=n;
tail=n;
return;
}
Node tail=head;
for(int i=1; i<p-1; i++) {
tail=tail.next;
}
if(tail==null)
{
System.out.print("Invalid position");
return;
}
n.next=tail.next;
tail.next=n;
if(n.next==null)
tail=n;
if(tail==null)
{
tail.next=n;
tail=n;
}
}
void display()
{
if(head==null)
{
System.out.println("Singly linked list is empty");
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
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


5. DOUBLY LINKED LIST INSERT AT FIRST
import java.util.*;
class Node
{
int data;
Node next,prev;
Node(int d)
{
this.data=d;
this.next=null;
this.prev=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
}
else
{
tail.next=n;
tail=n;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head.prev=n;
head=n;
return;
}
}
void display()
{
if(head==null)
{
System.out.println("Doubly linked list is empty");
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
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


6. DOUBLY LINKED LIST INSERT AT POSITION
import java.util.*;
class Node
{
int data;
Node next,prev;
Node(int d)
{
this.data=d;
this.next=null;
this.prev=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
}
else
{
tail.next=n;
tail=n;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head.prev=n;
head=n;
return;
}
Node tail=head;
for(int i=1; i<p-1; i++)
{
tail=tail.next;
}
if(tail==null)
{
System.out.print("Invalid position");
return;
}
n.next=tail.next;
n.prev=tail;
tail.next=n;
tail.next.prev=n;
}
void display()
{
if(head==null)
{
System.out.println("Doubly linked list is empty");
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
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


7. DOUBLY LINKED LIST INSERT AT END
import java.util.*;
class Node
{
int data;
Node next,prev;
Node(int d)
{
this.data=d;
this.next=null;
this.prev=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
}
else
{
tail.next=n;
tail=n;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head.prev=n;
head=n;
return;
}
Node tail=head;
for(int i=1; i<p-1; i++)
{
tail=tail.next;
}
if(tail==null)
{
System.out.print("Invalid position");
return;
}
n.next=tail.next;
n.prev=tail;
tail.next=n;
tail.next.prev=n;
if(n.next==null)
{
tail=n;
}
}
void display()
{
if(head==null)
{
System.out.println("Doubly linked list is empty");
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
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


8. CIRCULAR SINGLY LINKED LIST INSERT AT FIRST
import java.util.*;
class Node
{
int data;
Node next;
Node(int d)
{
this.data=d;
this.next=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
tail.next=head;
}
else
{
tail.next=n;
tail=n;
tail.next=head;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head=n;
tail.next=head;
return;
}
}
void display()
{
if(head==null)
{
System.out.println("Circular Singly linked list is empty");
return;
}
else
{
Node tail=head;
do
{
System.out.print(tail.data+" ");
tail=tail.next;
} while(tail!=head);
}
}
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}


9. CIRCULAR LINKED LIST INSERT AT POSITION && END
import java.util.*;
class Node
{
int data;
Node next;
Node(int d)
{
this.data=d;
this.next=null;
}
}
class Main
{
Node head,tail;
void insert(int d)
{
Node n= new Node(d);
if(head==null)
{
head = n;
tail = n;
tail.next=head;
}
else
{
tail.next=n;
tail=n;
tail.next=head;
}
}
void iap(int p, int d1)
{
Node n = new Node(d1);
if(p==1)
{
n.next=head;
head=n;
tail.next=head;
return;
}
for(int i=0; i<p-1; i++)
{
tail=tail.next;
}
if(tail==null)
{
System.out.print("Invalid position");
}
n.next=tail.next;
tail.next=n;
if(n.next==null)
{
n.next=head;
tail=n;
}
}
void display()
{
if(head==null)
{
System.out.println("Circular Singly linked list is empty");
return;
}
else
{
Node tail=head;
do
{
System.out.print(tail.data+" ");
tail=tail.next;
} while(tail!=head);
}
}
public static void main (String[] args)
{
Scanner sc = new Scanner(System.in);
int d = sc.nextInt();
Main obj = new Main();
while(d!=-1)
{
obj.insert(d);
d = sc.nextInt();
}
int p=sc.nextInt();
int d1 = sc.nextInt();
obj.iap(p,d1);
obj.display();
}
}

