package b_arrays;

public class ArrayDemo {
    public static void main(String[]args){
        int[] arr= { };
        System.out.println( arr);
        int sum=0;


        for(int i=0;i<arr.length;i++){
            sum= sum +arr[i];
        }
        System.out.println("sum of element of Arrays.array is : " + sum );
        float average = sum/ arr.length;
        System.out.println("Arrays.average of element of Arrays.array is: " + average);
    }
}
