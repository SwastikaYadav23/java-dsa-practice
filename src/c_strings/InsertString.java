package c_strings;

import java.lang.*;
public class InsertString {
    public static String insertString(String originalString, String stringToBeInserted, int index)
    {

        String newString = "";

        for (int i = 0; i < originalString.length(); i++) {

            newString += originalString.charAt(i);

            if (i == index) {
                newString += stringToBeInserted;
            }
        }

        return newString;
    }


    public static void main(String[] args)
    {

        String originalString = "swastika'scode";
        String stringToBeInserted = "First";
        int index = 9;

        System.out.println("Original String: "
                + originalString);
        System.out.println("String to be inserted: "
                + stringToBeInserted);
        System.out.println("String to be inserted at index: "
                + index);


        System.out.println("Modified String: "
                + insertString(originalString,
                stringToBeInserted,
                index));
    }
}

