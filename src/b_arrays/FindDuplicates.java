package b_arrays;

public class FindDuplicates {
    public static void main(String[]args){
        int[] arr ={1,2,2,3,4,4,5,6,6,6,6,7};

        int length=arr.length;
        int j=0;
        for (int i=0;i<length-1;i++){
            if (arr[i] != arr[i+1]){
                arr[j++]=arr[i];
            }
        }
        arr[j++]=arr[length-1];
        for (int k=0;k<j;k++){
            System.out.println(arr[k]);
        }
    }
}

