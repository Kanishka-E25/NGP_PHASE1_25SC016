//1.Getting String Input and printing it
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        System.out.println(s1);
    }
}
//2.To print number of characters without inbuilt methods
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int c=0;
        for(char ch:s.toCharArray())
        c++;
        System.out.print(c);
    }
}
//3.Program for printing no of words
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().trim();
        int w=0;
        for(char ch:s.toCharArray())
        {
            if(ch==' ')
            w++;
        }
        System.out.println("No of words: "+(w+1));
     
    }
}
//4. No of vowels
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine().toUpperCase();
        int w=0;
        for(char ch:s.toCharArray())
        {
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
            w++;
        }
        System.out.println("No of vowels: "+w);
     
    }
}
//5.Uppercase to Lowercase without using inbuilt method
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        
       for(char ch:s.toCharArray())
        {
           System.out.print((char)(ch+32));
        }
        
     
    }
}
//6.Lowercase to Uppercase without using inbuilt method
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        
       for(char ch:s.toCharArray())
        {
           System.out.print((char)(ch-32));
        }
        
     
    }
}
//7. Toggling the case
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        
       for(char ch:s.toCharArray())
        {
           if(ch>65&&ch<90)
           System.out.print((char)(ch+32));
           else if(ch>97&&ch<122)
           System.out.print((char)(ch-32));
           else
           System.out.print(ch);
        }
        
     
    }
}
//8. Reverse of a string
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String rev=" ";
       for(char ch:s.toCharArray())
        {
         rev=ch+rev;  
        }
        
     System.out.print(rev);
    }
}
//9. Unique elements
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
       int arr=new int[256];
       for(char ch:s.toCharArray())
        {
        arr[ch]++; 
        }
        for(int i=0;i<256;i++)
        {
            if(arr[i]==1)
            System.out.print((char)(i));
        }
    }
}
//10. Duplicate Elements
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
       int arr[]=new int[256];
       for(char ch:s.toCharArray())
        {
        arr[ch]++; 
        }
        for(int i=0;i<256;i++)
        {
            if(arr[i]>1)
            System.out.print((char)(i));
        }
    }
}
//11.frequency of all letters
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
       int arr[]=new int[256];
       for(char ch:s.toCharArray())
        {
        arr[ch]++; 
        }
        for(int i=0;i<256;i++)
        {
            if(arr[i]>0)
        System.out.println((char)(i)+"-"+arr[i]+" ");
        }
    }
}
//12.Palindrome or not
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
       String rev=" ";
       for(char ch:s.toCharArray())
        rev=ch+rev;
        if(s.equals(rev))
        System.out.println("PALINDROME");
        else
        System.out.println("NOT PALINDROME");
        
    }
}
//13.Appending using StringBuilder
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s1=sc.nextLine();
		String s2=sc.nextLine();
		StringBuilder sb=new StringBuilder(s1);
		sb.append(s2);
		System.out.print(sb);
	}
}
//14. Deleting a particular given character
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s1=sc.nextLine();
		int n=sc.nextInt();
		
		StringBuilder sb=new StringBuilder(s1);
		sb.deleteCharAt(n);
		System.out.print(sb);
	}
}
//15.Reversing each word 
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String rev = "";

        for(char ch : s.toCharArray()) {
            if(ch == ' ') {
                System.out.print(rev + " ");
                rev = "";
            }
            else {
                rev = ch + rev;
            }
        }

        System.out.print(rev);
    }
}


