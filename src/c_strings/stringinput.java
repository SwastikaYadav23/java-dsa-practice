package c_strings;

import java.util.Scanner;
public class stringinput {
    public static void main(String []args){
        Scanner in = new Scanner(System.in);

        System.out.println("Enter firstsubject:");
        String firstsubject = in.nextLine();

        System.out.println("Enter secondsubject:");
        String secondsubject = in.nextLine();

        System.out.println("Enter thirdsubject:");
        String thirdsubject = in.nextLine();

        System.out.println("Enter forthsubject:");
        String forthsubject = in.nextLine();

        System.out.println("Enter fifthsubject:");
        String fifthsubject = in.nextLine();

        System.out.println("the subjects are:");
        System.out.println(firstsubject);
        System.out.println(secondsubject);
        System.out.println(thirdsubject);
        System.out.println(forthsubject);
        System.out.println(fifthsubject);
    }
}

