package b_arrays;

import java.util.Scanner;
public class ArrayBasics {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;
        int m;
        System.out.println("Enter the number of  element");
        n = in.nextInt();
        System.out.println("Enter the elements");
        int[] arr = new int[100];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();

        }
        System.out.println("Elements of Arrays.array are: ");
        for(int i=0;i<n;i++)
        {
            System.out.println( arr[i]);
        }
        System.out.println("provide a number which u want to search");
        m=in.nextInt();
        for(int i=0;i<n;i++) {
            if (arr[i] == m) {
                System.out.println("yes");
                return;
            }
        }

        System.out.println("no");
    }
}

