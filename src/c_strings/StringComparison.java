package c_strings;                                       //comparing two strings in java

import java.util.Objects;
public class StringComparison {
    public static void main(String[]args){
        String s1="java";
        String s2="java";
        //System.out.println(s1.compareTo(s2));            //using String.compareto()

        System.out.println(Objects.equals(s1, s2));         //using Obects.equals()
    }
}
