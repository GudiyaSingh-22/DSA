package Revision35;

public class fourteen {
    public static void main(String[] args) {
        int[] arr = {2,3,5,7,9};
        int target = 7; 
        Search(arr, target);
    }
    static void Search(int[] arr , int target){
        for (int i = 0; i < arr.length; i++) {
            int element = arr[i];
            if (element == target) {
                System.out.println(element);
            }
            System.out.println("not found");
        }
    }
}
