package b_arrays;

public class ArrayEquality {
    public static void main(String[]args){
        int[] a1 ={1,2,3,4,5};
        int[] a2 ={1,2,3,4,5};
        boolean status= true;
        if(a1.length == a2.length){
            for(int i=0;i<a1.length;i++){
                if(a1[i] !=a2[i]){
                    status= false;
                    System.out.println("arrays are not equal");
                }
            }

        }
        else{
            System.out.println("arrays are not equal");   //(or we can print arrays are not equal)
        }
        if(status){
            System.out.println("Arrays.array are equal");
        }
    }
}
