package c_strings;

import java.util.Scanner;
public class strinp {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
       /* String firstname = "Swastika";
        String lastname = "yadav";

        //concatenation
        String fullname =firstname +"@"+ lastname;
        System.out.println(fullname.length());

        //charat
        for(int i=0;i<fullname.length();i++){
            System.out.println(fullname.charAt(i)); */


        //compare
        String name1="swastika";
        String name2="Swastika";

        //s1 > s2: (+)ve value
        //s1 = s2: 0
        //s1 < s2: (-)ve value:

        if(name1.compareTo(name2) ==0) {
            System.out.println("String are equal");
        }
        else {
            System.out.println("Strings are not equal");
        }

    }
}


