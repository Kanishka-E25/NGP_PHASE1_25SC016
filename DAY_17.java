1.DOUBLY CIRCULAR LINKED LIST
import java.util.*;
class node{
    int data;
    node next,prev;
    node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
public class Main
{
    node head,tail;
    void insert(int data){
        node n=new node(data);
        if(head==null){
            head=n;
            tail=n;
        }
        else{
            tail.next=n;
            n.prev=tail;
            tail=n;
            tail.next=head;
        }
    }
    void display(){
        if(head == null){
            System.out.println("EMPTY");
        }
        else{
            tail=head;
            do{
                System.out.print(tail.data+" ");
                tail=tail.next;
            }while(tail!=head);
        }
    }
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
Main m = new Main();
int d=sc.nextInt();
while(d!=-1){
   m.insert(d);
   d=sc.nextInt();
}
m.display();
}
}

2.INSERTION IN SINGLY LINKED LIST
import java.util.*;
class Node{
    int data;
    Node next;
    Node(int d){
        this.data=d;
        this.next=null;
    }
}
public class Main
{
    Node head,tail;
    void insert(int d){
        Node n = new Node(d);
        if(head==null){
            head = n;
            tail = n;
        }
        else{
            tail.next=n;
            tail=n;
        }
    }
    void display(){
        if(head == null){
            System.out.println("empty");
            return;
        }
        else{
            Node t =head;
            while(t!=null){
                System.out.print(t.data+" ");
                t=t.next;
            }
        }
    }
    void insert(int data,int pos){
        Node n = new Node(data);
        if(pos ==1){
            n.next=head;
            head = n;
            return;
        }
        Node temp=head;
        for(int i=1;i<pos-1;i++){
            temp=temp.next;
            if(temp == null){
                System.out.println("Invalid");
                return;
            }
        }
        n.next=temp.next;
        temp.next=n;
        temp=null;
    }
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int d=sc.nextInt();
Main m = new Main();
while(d!= -1){
   m.insert(d);
   d=sc.nextInt();
}
int data = sc.nextInt();
int pos = sc.nextInt();
m.insert(data,pos);
m.display();
}
}

3.INSERTION IN DOUBLY LINKED LIST
import java.util.*;
class Node{
    int data;
    Node next,prev;
    Node(int d){
        this.data=d;
        this.next=null;
        this.prev=null;
    }
}
public class Main
{
    Node head,tail;
    void insert(int d){
        Node n = new Node(d);
        if(head==null){
            head = n;
            tail = n;
        }
        else{
            tail.next=n;
            n.prev = tail;
            tail=n;
        }
    }
    void display(){
        if(head == null){
            System.out.println("empty");
            return;
        }
        else{
            tail=head;
            while(tail!=null){
                System.out.print(tail.data+" ");
                tail=tail.next;
            }
           
        }
    }
    void insert(int data,int pos){
        Node n = new Node(data);
        if(pos==1){
            head.prev=n;
            n.next=head;
            head=n;
            return;
        }
        Node temp=head;
        for(int i=1;i<pos-1;i++){
            temp=temp.next;
            if(temp==null){
                System.out.println("INVALID");
                return;
            }
        }
        if(temp.next==null){
            temp.next=n;
            n.prev=temp;
            return;
        }
        n.next=temp.next;
        temp.next.prev=n;
        temp.next=n;
        n.prev=temp;
    }
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int d=sc.nextInt();
Main m = new Main();
while(d!= -1){
   m.insert(d);
   d=sc.nextInt();
}
int data = sc.nextInt();
int pos = sc.nextInt();
m.insert(data,pos);
m.display();
}
}
