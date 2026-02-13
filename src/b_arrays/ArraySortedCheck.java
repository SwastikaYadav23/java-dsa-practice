package b_arrays;

public class ArraySortedCheck {
    public static void main(String[]args){
        int[] arr={1,3,4,2,9};
        int temp= arr[0];
        boolean flag=false;

        for (int i=1;i<arr.length;i++){
            if(temp<arr[i]){
                temp=arr[i];
            }
            else{
                flag=true;
                break;
            }
        }
        if(flag)
            System.out.println("not sorted");
        else{
            System.out.println("sorted");
        }
    }
}
