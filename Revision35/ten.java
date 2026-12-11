package Revision35;
import java.util.*;
public class ten {
    public static void main(String[] args) {
        // int[] arr = {1,2,3,4,5};
         int sum = 0;
        int [] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(sum);
    }
}
