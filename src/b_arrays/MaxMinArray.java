package b_arrays;

public class MaxMinArray {
    public static void main(String[]args){
        int[] arr = {25,67,78,45,78};
       /* int max= Arrays.arr[0];
        for(int i=1;i<Arrays.arr.length;i++){
            if (Arrays.arr[i]>max){
                max=Arrays.arr[i];
            }
        }
        System.out.println("max = " + max);*/


        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("min = " + min);
    }
}
