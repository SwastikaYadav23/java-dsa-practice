package a_basics;

import java.util.Scanner;
public class SwitchCase {
    public static void main(String[]args){
        System.out.println("enter fahrenheit temperature");
        Scanner in = new Scanner (System.in);
        float a;
        a = in.nextFloat();
        float celsius= ((a-32)*5)/9;
        System.out.println("temperature in celsius is:"+celsius);
    }
}
