
package c_strings;

import java.util.Arrays;
public class SwapPairsArray {
    public static void main(String[] args){
        String str="COMPUTER";
        swapPair(str);
    }

    private static void swapPair(String str) {
        char[] charArr = str.toCharArray();
        for (int i = 0; i < charArr.length - 1; i = i + 2) {
            char temp = charArr[i];
            charArr[i] = charArr[i + 1];
            charArr[i + 1] = temp;

        }
        System.out.println(Arrays.toString(charArr));
    }
}
