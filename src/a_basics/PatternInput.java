package a_basics;                                                  // 9 MAY 2024

//print the a_basics.pattern by taking the number of rows and coloumns from the user

import java.util.Scanner;
public class PatternInput {
    public static void main(String[]args){
        Scanner in = new Scanner (System.in);
//        int n;
//        int m;
//        System.out.println("Enter total number of rows");
//        n = in.nextInt();
//        System.out.println("Enter total number of coloumn");
//        m = in.nextInt();
        // outer loop
        for(int i=1; i<=5; i++){
            // inner loop
            for(int j=1 ; j<=i ; j++){
                System.out.print(i+""+j+" ");
            }
            System.out.println();
        }
    }
}
