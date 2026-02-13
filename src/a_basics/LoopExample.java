package a_basics;                                              // 7 may 2024

//sum of first n natural num

import java.util.Scanner;
public class LoopExample {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        // int n;
        //  System.out.println("Enter number");
        //  n = sc.nextInt();

        //  int sum = 0;
        // for(int i = 0 ; i<= n ; i++){
        // sum = sum + i;
        // }
        // System.out.println(sum);


        //a_basics.table of a number input by the user

        int a;
        System.out.println("enter number");
        a = sc.nextInt();

        for(int i = 1; i<10 ; i++){
            System.out.println(a + "*"+ i + "=" + a*i );
        }
    }
}


