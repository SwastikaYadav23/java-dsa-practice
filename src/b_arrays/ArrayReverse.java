package b_arrays;

import java.util.Scanner;
public class ArrayReverse {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of element");
        n = in.nextInt();
        System.out.println("Enter the element");
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println("reversed Arrays.array is");
        for(int i=arr.length-1 ;i>=0; i--){
            System.out.println(arr[i]);
        }
    }
}
