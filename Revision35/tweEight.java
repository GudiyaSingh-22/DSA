package Revision35;
import java.util.*;
public class tweEight {
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(90);
        list.add(40);
        list.add(50);
        list.add(60);
        System.out.println(list);
        int max = list.get(0);
        for (int i = 0; i < list.size(); i++) {
            if (max<list.get(i)) {
                max = list.get(i);
            }
        }
        System.out.println(max);
    }
}
