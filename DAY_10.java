class GFather{
    void gen1(){
        System.out.println("Silver");
    }
}
class Father extends GFather{
    void gen2(){
        System.out.println("Gold");
    }
}
public class Main{
    public static void main(String[] args){
        Father f=new Father();
        f.gen1();
        f.gen2();
    }
}
