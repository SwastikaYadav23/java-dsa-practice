package a_basics;

import java.util.Scanner;

public class ElseIfDemo {
    public static void main(String[]args){
        Scanner in=  new Scanner (System.in);
        int age;
        System.out.println("enter your age");
        age = in.nextInt();
        if(age>56) {
            System.out.println("you are experienced!");
        }
        else if(age>46){
            System.out.println("you are semi-experienced");
        }
        else{
            System.out.println("you are not experienced");
        }
    }
}
