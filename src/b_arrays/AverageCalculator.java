package b_arrays;

import java.util.Scanner;
public class AverageCalculator {
    public static void main(String[]args){
        int[] arr =new int[5];
        int sum=0;
        double avg;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Arrays.array element");
        for(int i=0;i<5;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<5;i++){
            System.out.println(arr[i] + " ");
        }
        for(int i=0;i<5;i++){
            sum=sum+arr[i];
        }
        avg=sum/5;
        System.out.println(sum+" "+avg);
    }
}

