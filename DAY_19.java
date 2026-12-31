\\1.Queue using linkedlist
  import java.util.*;
class Node{
  int data;
  Node next;
  Node(int d){
    this.data=d;
    this.next=null;
  }
}
class Queue{
  Node front,rear;
  Queue(){
    this.front=null;
    this.rear=null;
  }
  void Enqueue(int d){
    Node n=new Node(d);
    if(rear==null){
      front=n;
      rear=n;
  
    }
    else{
    rear.next=n;
    rear=n;}
    System.out.println(rear.data+" ");
    
  }
  void Dequeue(){
    if(front==null){
      System.out.println("Queue is Empty");
     return;
    }
    System.out.println(front.data);
    front=front.next;
  }
void display(){
  if(front==null){
    System.out.println("Queue is Empty");
   return;
  }
  
  Node temp=front;
  while(temp!=null){
    System.out.println(temp.data);
    temp=temp.next;
  }System.out.println();
}
  
}
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    Queue q=new Queue();
    while(true){
      System.out.println("1.Enqueue\n2.Dequeue\n3.Display\n4.Exit");
      System.out.println("Enter your choice:");
      int choice=sc.nextInt();
     switch(choice){
        
        case 1:
          System.out.println("Enter an element:");
          int d=sc.nextInt();
          q.Enqueue(d);
          break;
        case 2:
          q.Dequeue();
          break;
        case 3:
          q.display();
          break;
        case 4:
          return;
        default:
        System.out.println("Invalid Input");
        break;
      }
    }
  }
}
\\2.Reversing a string using stack
import java.util.*;
class Stack{
  char arr[];
  int n;
  int top;
  Stack(int size){
    this.n=size;
    arr=new char[n];
    this.top=-1;
  }
void push(char ch){
  if(top==n-1)
  {
    System.out.println("Stack Overflow");
    return;
  }
  else{
    arr[++top]=ch;
  }
}
char pop(){
  if(top==-1){
    System.out.println("Stack is Empty");
    return '\0';
  }
  return arr[top--];
}
}
class Main{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    Stack sk=new Stack(s.length());
    for(int i=0;i<s.length();i++){
      sk.push(s.charAt(i));
      
    }
    for(int i=0;i<s.length();i++)
    System.out.print(sk.pop());
  }
}
\\3.Reversing a integer using stack
  import java.util.*;
class Stack{
  int n;
  int arr[];
  int top;
  Stack(int size){
    this.n=size;
    arr=new int[n];
    this.top=-1;
  }
  void push(int data){
    if(top==n-1)
    {System.out.println("Stack overflow");
    return;
  }
  arr[++top]=data;
}
int pop(){
  if(top==-1){
    System.out.println("Stack Underflow");
    return 0;
  }
  return arr[top--];
  
}}
public class Main{
  public static void main(String args[]){
   Scanner sc=new Scanner(System.in);
  int d=sc.nextInt();
   Stack s=new Stack(15);
   String st=String.valueOf(d);
   for(int i=0;i<st.length();i++){
     s.push(st.charAt(i)-'0');
   }
   for(int i=0;i<st.length();i++)
   System.out.println(s.pop());
  }
}
