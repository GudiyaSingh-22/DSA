package Revision35;

import java.util.Scanner;

public class four {
    public static void main(String[] args) {
        System.out.println(Even());
    }
    static boolean Even(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a no:");
    int a = sc.nextInt();
    if (a%2==0) {
        return true;
    }
    return false;
}
}
