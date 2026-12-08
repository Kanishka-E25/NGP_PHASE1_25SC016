//1.By using sequence character
class main{
    public static void main(String args[]){
        System.out.println("NGP \"CS\" batch");
    }
}
//2.Scanner
import java.util.*;
class main1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println(a%10);
    }
}
//3.float using format specifier
import java.util.*;
class main2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        float f=sc.nextFloat();
        System.out.printf("%.2f",f);
    }
}
//4.getting single character as input
import java.util.*;
class main3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        System.out.print(ch);
    }
}
//5.equal or not
import java.util.*;
class main4{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a==0)
        System.out.println("Equal");
        else
        System.out.println("Not Equal");
    }
}
