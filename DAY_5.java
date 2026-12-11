//1.Hollow square pattern
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i,j;
        for( i=0;i<n;i++,System.out.println()){
            for( j=0;j<n;j++){
                if(i==0||i==n-1||j==0||j==n-1)
                System.out.print("*");
                else
                System.out.print(" ");
        }
    }
}
}
//2.diagonal stars
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for( row=0;row<n;row++,System.out.println()){
            for( col=0;col<n;col++){
                if(row==col||col==n-1-row)
                System.out.print("*");
                else
                System.out.print(" ");
        }
    }
}
}
//3. Alternate 0s and 1s
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int row,col;
        for( row=0;row<n;row++,System.out.println()){
            for( col=0;col<n;col++){
                if((row+col)%2==0)
                System.out.print("0");
                else
                System.out.print("1");
        }
    }
}
}
