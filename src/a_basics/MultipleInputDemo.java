package a_basics;

import java.util.Scanner;
public class MultipleInputDemo {
    public static void main(String[]args){
        Scanner in = new Scanner (System.in);
        int a;
        int b;
        System.out.println("Enter number 1");
        a = in.nextInt();
        System.out.println("Enter numbe 2");
        b = in.nextInt();
        int sum = a+b;
        System.out.print("the sum of these number is ");
        System.out.println(sum);
    }
}

