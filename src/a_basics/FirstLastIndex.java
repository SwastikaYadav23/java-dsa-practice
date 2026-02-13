package a_basics;

public class FirstLastIndex {
    public static void main (String[]args){
        int[] arr ={1,4,7,8,11,8,8,9,11,12,13};
        int search=11;
        int firstIndex=-1;
        int lastIndex=-1;

        for(int i=0;i<arr.length;i++){
            if (arr[i] == search && firstIndex==-1){
                firstIndex=i;
            }
            if (arr[i] == search && firstIndex != -1){
                lastIndex=i;
            }

        }
        System.out.println("first index" + firstIndex);
        System.out.println("Last index" + lastIndex);
    }
}