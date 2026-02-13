package c_strings;

import java.util.Scanner;
public class ReverseWords {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = in.nextLine();
        System.out.println(input);
        String[] arr = input.split(" ");
        String rev=" ";
        String sp =" ";
        for (int i = 0; i < arr.length; i++) {
            String str = arr[i];
            int len=str.length();
            for(int j=len-1; j>=0; j--) {
                rev = rev + str.charAt(j);
            }
            rev +=" ";
        }
        System.out.println(rev);
    }
}
