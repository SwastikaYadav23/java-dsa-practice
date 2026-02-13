package b_arrays;

import java.util.Scanner;
public class ArrayAverage {
    public static void main(String[]args){
        int[] arr =new int[5];
        Scanner in=new Scanner(System.in);
        int sum=0;
        double avg;
        System.out.println("Enter Arrays.array element");
        for(int i=0;i<5;i++){
            arr[i] =in.nextInt();
        }
        for (int i=0;i<5;i++){
            sum=arr[i]+sum;
        }
        avg=sum/5;
        System.out.println(sum+" " +avg);
    }
}
