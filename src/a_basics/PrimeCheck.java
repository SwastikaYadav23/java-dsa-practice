package a_basics;

import java.util.Scanner;
public class PrimeCheck {
    public static void main(String[]args){
        Scanner in= new Scanner (System.in);
        int n,count =0;
        System.out.println("Enter the number");
        n= in.nextInt();
        for (int i=1;i<=n;i++){
            if(n/i==1 ){                        // modulus = 0 se krenge
                count++;                      //yha output 2,3 and 7 leke ek baar chq krna hai becos condition valid nhi hote hue bhi ye 3 ko prime no. bta rha!
            }
        }
        if (count==2){
            System.out.println("it is prime number");
        }
        else{
            System.out.println("it is not prime number");
        }

    }
}
