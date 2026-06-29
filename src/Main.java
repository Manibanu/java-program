//import java.util.Arrays;

//class Main{
 //   public static void main(String[] args){
   //     int[] arr={1,2,3,4,5};
     //   for(int i=0;i<arr.length-1;i++){
       //     arr[i+1]=arr[i];
        //}
       // System.out.println(Arrays.toString(arr));
    //}
//}
class Main {
    public int[] runningSum(int[] nums) {
        for(int i=1;i<nums.length;i++){
            nums[i] += nums[i-1];

        }
        return nums;
    }
}