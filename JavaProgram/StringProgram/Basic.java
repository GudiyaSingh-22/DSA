package JavaProgram.StringProgram;

import java.util.Arrays;

public class Basic {
    public static void main(String[] args) {
    String s = "Gudiya";
    char[] arr = s.toCharArray();
    //System.out.println(Arrays.toString(arr));
    for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
    }
}
}