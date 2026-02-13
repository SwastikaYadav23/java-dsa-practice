package b_arrays;

import java.util.Scanner;
public class EvenNumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;
        System.out.println("Enter the range");
        n=in.nextInt();
        for (int i=0;i<n;i =i+2)
        {
            System.out.println(i);
        }

    }
}