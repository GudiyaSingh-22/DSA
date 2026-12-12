package Revision35;
import java.util.*;
public class tweSix {
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        System.out.println(list);
        list.remove(3);
        System.out.println(list);
        System.out.println(list.contains(50));
    }
}
