package Revision35;

public class five {
    public static void main(String[] args) {
        System.out.println(fact(0));
    }
    static int fact(int n){
        if (n==0 || n==1) {
            return 1;
        }
        int fact=1;
        for (int i = 1; i <= n; i++) {
            fact = i*fact;
        }
        return fact;
    }
}
