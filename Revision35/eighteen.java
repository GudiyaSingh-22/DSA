package Revision35;

public class eighteen {
    public static void main(String[] args) {
        String name = "Gudiya";
        char[] arr = name.toCharArray();
        int i = 0;
        int j = arr.length-1;
        while(i<j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        System.out.println(arr);
    }
}
