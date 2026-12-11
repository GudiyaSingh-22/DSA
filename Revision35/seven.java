package Revision35;

public class seven {
    public static void main(String[] args) {
        Swap();
    }
    static void Swap(){
        int a = 10;
        int b = 20;
        System.out.println("value of a:" +a);
        int temp = a;
        a=b;
        b=temp;
        System.out.println("value of a:" +a);
    }
}
