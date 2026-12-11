package Revision35;

public class eleven {
    public static void main(String[] args) {
        int[] arr = {4,8,3,2,5,6};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max<arr[i]) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
