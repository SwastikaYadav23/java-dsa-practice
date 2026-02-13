package a_basics;

import java.util.Scanner;
public class OddNumber {
    public static void main(String[]args){
        Scanner in = new Scanner (System.in);
        int n;
        System.out.println("Enter the range");
        n= in.nextInt();
        for(int i=1;i<n;i=i+2){
            System.out.println(i);
        }
    }
}
