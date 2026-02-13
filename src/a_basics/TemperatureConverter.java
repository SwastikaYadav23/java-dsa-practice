package a_basics;/*import java.util.*;
public class code_ifelse2 {
    public static void main(String[]args){
     Scanner in = new Scanner (System.in);
     String c_strings.str;
        System.out.println("enter the days name");
        c_strings.str = in.nextLine();
        System.out.println(c_strings.str);
        if (c_strings.str.equals("Mon") || c_strings.str.equals("tue") || c_strings.str.equals("wed") || c_strings.str.equals("thu") || c_strings.str.equals("fri")){
            System.out.println("it is week days");
        }
        else if(c_strings.str.equals("sat")){
            System.out.println("it is saturday");
        }
            else if(c_strings.str.equals("sunday")){
            System.out.println("it is sunday");
        }
            else{
            System.out.println("you are providing invalid input");
        }
    }
    }

 */

import java.util.*;
public class TemperatureConverter {
    public static void main(String[]args){
        Scanner in = new Scanner (System.in);
        String str;
        System.out.println("enter temperature type");
        str= in.nextLine();

        if(str.equals("fahrenheit" )){
            System.out.println("enter fahrenheit value");
            float a;
            a = in.nextFloat();
            float celcius= (a+ 100);

            System.out.println("the temperature in celsius is:" +celcius);
        }
        else if(str.equals("celcius")){
            System.out.println("enter celcius value");
            float b;
            b =in.nextFloat();
            float fahrenheit=(b+300);
            System.out.println("the temperature in fahrenheit is:" +fahrenheit);
        }
    }
}


