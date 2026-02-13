package c_strings;

//getting the character at a given index
public class StringCharAccess {
    public static void main(String[] args){
        String str= "Swastika Yadav";
        System.out.println("Original string are: " + str);
        int index1=str.charAt(0);
        int index2=str.charAt(10);
        int val1 = str.codePointAt(1);
        int val2 = str.codePointAt(9);
        int val3 = str.codePointBefore(1); //Retrieve the Unicode code point before the character at index 1 in the string.
        int val4 = str.codePointBefore(9);
        System.out.println("The character at position 0 is: "+(char)index1);
        System.out.println("The character at position 10 is: "+(char)index2);
        System.out.println("Character(unicode point) = " + val1);
        System.out.println("Character(unicode point) = " + val2);
        System.out.println("Character(unicode point) = " + val3);
        System.out.println("Character(unicode point) = " + val4);
    }
}


