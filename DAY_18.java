//1. Stack using array
import java.util.*;
class Stack{
  int n;
  int arr[];
  int top;
  Stack(int size){
    this.n=size;
    arr=new int[size];
    this.top=-1;
  }
  void push(int d){
    if(top==n-1){
    System.out.println("Stack overflow");
    return;
  }
  arr[++top]=d;
  System.out.println(arr[top]+" ");}
  void pop(){
    if(top==-1){
      System.out.println("Stack underflow");
      return;
    }
    System.out.println(arr[top]+" ");
    top--;
  }
  void peek(){
    if(top==-1){
      System.out.println("Stack underflow");
      return;
    }
    System.out.println(arr[top]);
  }
  void display(){
    if(top==-1){
      System.out.println("Stack underflow");
      return;
    }
    for(int i=top;i>=0;i--){
      System.out.println(arr[i]+" ");
      System.out.println();
    }
  }
  
}
//2.Stack using Linkedlist
public class Main
{
  
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int size=sc.nextInt();
	Stack s=new Stack(size);
	while(true){
	System.out.println("1.push\n2.pop\n3.peek\n4.display\n5.Exit");
System.out.println("Enter the choice:");
int choice=sc.nextInt();
	  switch(choice){
	    case 1:
	      System.out.println("Enter element:");
	      int data=sc.nextInt();
	      s.push(data);
	      break;
	     case 2:
	       s.pop();
	       break;
	     case 3:
	       s.peek();
	       break;
	     case 4:
	       s.display();
	       break;
	     case 5:
	       return;
	     default:
	     System.out.println("Invalid choice");
	  }
	}
	}
}
//3.Balancing the symbols using stack
import java.util.*;
public class Main
{	static char arr[];
	static int top=-1;
	static void push(char ch) {
		arr[++top]=ch;
	}
	static char pop() {
		return arr[top--];


	}
	static boolean isEmpty() {
		return top==-1;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String braces=sc.nextLine();
		arr=new char[braces.length()];
		boolean valid=true;
		for(int i=0; i<braces.length(); i++) {
			char ch=braces.charAt(i);
			if(ch=='('||ch=='{'||ch=='[')
				push(ch);
			else if(ch==')'||ch=='}'||ch==']') {
				if(isEmpty()) {
					valid=false;
					break;
				}
				char t=pop();
				if(ch==')'&&t!='('||ch==']'&&t!='['||ch=='}'&&t!='{') {
					valid=false;
					break;
				}
			}
		}
		if(valid)
			System.out.println("Valid");
		else
			System.out.println("Invalid");


	}
}
//4.Queue using array
import java.util.*;
class Queue{
  int rear,front;
  int arr[];
  int n;
  Queue(int size){
    this.n=size;
    arr=new int[size];
    this.rear=-1;
    this.front=0;
  }
  void Enqueue(int d){
    if(rear==n-1){
      System.out.println("Queue is Full");
      return;}
    arr[++rear]=d;
    System.out.println(arr[rear]+" ");
    }
 void Dequeue(){
    if(front>rear)
    {
      System.out.println("Queue is Empty");
      return;
    }
    System.out.println(arr[front++]);
  }
   void display(){
    if(front>rear)
    {
      System.out.println("Queue is Empty");
      return;
    }
    for(int i=front;i<=rear;i++){
      System.out.print(arr[i]+" ");
      System.out.println();      
    }
  
  
  }
  
}
public class Main
{
  
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	Queue q=new Queue(n);
	while(true){
	  System.out.println("\n1.Enqueue\n2.Dequeue\n3.Display\n4.Exit");
	  System.out.println("Enter your choice:");
	  int choice=sc.nextInt();
	  switch(choice){
	    case 1:
	      System.out.println("Enter an element:");
	      int element=sc.nextInt();
	      q.Enqueue(element);
	      break;
	     case 2:
	       q.Dequeue();
	       break;
	     case 3:
	       q.display();
	       break;
	     case 4:
	       return;
	      
	  }
	}
	
}
}
//5.Queue using Linked List
import java.util.*;

class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

class Queue {
    Node front, rear;

    void enqueue(int d) {
        Node n = new Node(d);

        if (front == null) {
            front = rear = n;
        } else {
            rear.next = n;
            rear = n;
        }

        System.out.println(d);
    }

    void dequeue() {
        if (front == null) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println(front.data);
            front = front.next;

            if (front == null)
                rear = null;
        }
    }

    void display() {
        Node temp = front;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue q = new Queue();

        while (true) {
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    q.enqueue(sc.nextInt());
                    break;

                case 2:
                    q.dequeue();
                    break;

                case 3:
                    q.display();
                    break;

                case 4:
                    return;
            }
        }
    }
}

