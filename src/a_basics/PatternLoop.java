package a_basics;                                 // 8 MAY 2024

// PATTERN QUESTIONS
/* public class Basics.loopspattern {
    public static void main(String []args){
        int n = 4;
        int m = 5;
        for(int i = 1; i<=n ; i++){
            for (int j = 1 ; j<=m ;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

// FOR LOOPS  (NESTED LOOPS)
public class PatternLoop {
    public static void main(String[] args) {
        int i = 1;

        while (i <= 4) {
            System.out.println("hi " + i);

            int j = 1;
            while (j <= 3) {
                System.out.println("hello " + j);
                j++;
            }
            i++;
        }
    }
}

