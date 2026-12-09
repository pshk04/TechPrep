import java.util.*;

public class RemoveElement {

    public static void main(String[] args) {
        int[][] nums = {
                {3,2,2,3},
                {0,1,2,2,3,0,4,2}
        };

        int[] vals = {3,2};

        for(int i = 0 ; i < nums.length; i++){
            System.out.println(Arrays.toString(removeElement(nums[i], vals[i])));
        }
    }

    public static int[] removeElement(int[] nums, int val) {

        int k = 0;

        for(int i = 0 ; i < nums.length; i++){
            if(nums[i] != val){
                nums[k] = nums[i];
                k++;
            }
        }

        int[] result = new int[k];

        for(int i = 0 ; i < k; i++){
            result[i] = nums[i];
        }
        return result;

    }

}
