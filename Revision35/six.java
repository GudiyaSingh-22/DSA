package Revision35;

public class six {
    public static void main(String[] args) {
        System.out.println(Prime(13));
    }
    static boolean Prime(int n){
        for (int i = 2; i <=n; i++) {
            if (n%i==0) {
                return false;
            }
        }
    return true;
    }
}
