package Revision35;

public class three {
    public static void main(String[] args) {
        System.out.println(Max(50, 30));
    }
    static int Max(int a , int b){
        if (a>b) {
            System.out.println("a");
            return a;
        }
        System.out.println("b");
        return b;
    }
}
