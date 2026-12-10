package Revision35;
import java.util.*;
public class two {
    public static void main(String[] args) {
        System.out.println(Sum());
    }
    static int Sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first no:");
        int a = sc.nextInt();
        System.out.println("Enter the second no:");
        int b = sc.nextInt();
        System.out.println("Sum is :");
        int add = a+b;
        return add;
       // sc.close();
    }
}
