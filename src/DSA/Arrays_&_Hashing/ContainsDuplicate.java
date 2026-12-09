import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public static void main(String[] args) {
        int[][] nums = {
                {1, 1, 2, 3},
                {1, 2, 3, 4}
        };

        for(int i = 0 ; i < nums.length; i++){
            System.out.println(hasDuplicate(nums[i]));
        }
    }

    public static boolean hasDuplicate(int[] nums) {

        Set<Integer> numsSet = new HashSet<>();

        for(int num : nums){
            numsSet.add(num);
        }

        return nums.length != numsSet.size();
    }
}
