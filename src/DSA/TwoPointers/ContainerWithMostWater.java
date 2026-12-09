import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContainerWithMostWater {

    public static void main(String[] args) {
        int[][] heights = {
                {2,9,1,4,7,8},
                {5,6,9,8,3,2}
        };

        for(int i = 0 ; i < heights.length; i++){
            System.out.println(maxArea(heights[i]));
        }
    }

    public static int maxArea(int[] height) {
        List<Integer> waterCapacityList = new ArrayList<>();
        int waterCapacity = 0;

        for(int i = 0; i < height.length - 1; i++){
            for(int j = 1; j < height.length; j++){
                waterCapacity = Math.min(height[i], height[j]) * (j - i);
                waterCapacityList.add(waterCapacity);
            }
        }

        return Collections.max(waterCapacityList);
    }

}
