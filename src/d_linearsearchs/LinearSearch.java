package d_linearsearchs;

public class LinearSearch {
    public static void main(String []args){
        int [] num={23,24,35,4,6};
        int target=24;
        int ans=linearsearch(num,target);
        System.out.println(ans);

    }
    static int linearsearch (int []arr,int target){
        if(arr.length==0){
            return -1;
        }
        for(int index=0;index<arr.length;index++){
            int element = arr[index];
            if(element==target){
                return index;
            }
        }
        return -1;
    }
 /*   public static void main(String[] args) {
        String name = "kunal";
        System.out.println(Arrays.toString(name.toCharArray())); */
}





